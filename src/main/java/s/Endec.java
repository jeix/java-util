package s;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

public class Endec {

	private static final String RSA = "RSA";
	private static final int KEY_SIZE = 2048;
	private static final String TRANSFORMATION = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
	private static final OAEPParameterSpec OAEP_PARAMS =
			new OAEPParameterSpec(
					"SHA-256",
					"MGF1",
					MGF1ParameterSpec.SHA256,
					PSource.PSpecified.DEFAULT
			);

	private static final long TTL = 86_400L;

	/**
	 * @return (개인키, 공용키)
	 */
	public static Pair<String,String> generateKeyPair() {
		try {
			KeyPairGenerator generator = KeyPairGenerator.getInstance(RSA); // java.security.NoSuchAlgorithmException
			generator.initialize(KEY_SIZE);
			KeyPair keyPair = generator.generateKeyPair();
			PrivateKey privateKey = keyPair.getPrivate();
			PublicKey publicKey = keyPair.getPublic();
			String prk = encodeBinary(privateKey.getEncoded());
			String puk = encodeBinary(publicKey.getEncoded());
			return Pair.of(prk, puk);
		} catch (GeneralSecurityException ex) {
			throw new RuntimeException(ex);
		}
	}

	public static String decrypt(String gram, String prk) {
		try {
			byte[] encrypted = decodeBinaryUrlSafe(gram);
			byte[] prkBytes = decodeBinary(prk);
			KeySpec keySpec = new PKCS8EncodedKeySpec(prkBytes);
			PrivateKey privateKey = KeyFactory.getInstance(RSA).generatePrivate(keySpec); // java.security.NoSuchAlgorithmException, java.security.spec.InvalidKeySpecException
			Cipher cipher = Cipher.getInstance(TRANSFORMATION); // java.security.NoSuchAlgorithmException
			cipher.init(Cipher.DECRYPT_MODE, privateKey, OAEP_PARAMS); // java.security.InvalidKeyException
			byte[] decrypted = cipher.doFinal(encrypted); // javax.crypto.IllegalBlockSizeException
			return new String(decrypted, StandardCharsets.UTF_8);
		} catch (GeneralSecurityException ex) {
			throw new RuntimeException(ex);
		}
	}

	public static String encrypt(String s, String puk) {
		try {
			byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
			byte[] pukBytes = decodeBinary(puk);
			KeySpec keySpec = new X509EncodedKeySpec(pukBytes);
			PublicKey publicKey = KeyFactory.getInstance(RSA).generatePublic(keySpec); // java.security.NoSuchAlgorithmException, java.security.spec.InvalidKeySpecException
			Cipher cipher = Cipher.getInstance(TRANSFORMATION); // java.security.NoSuchAlgorithmException
			cipher.init(Cipher.ENCRYPT_MODE, publicKey, OAEP_PARAMS); // java.security.InvalidKeyException
			byte[] encrypted = cipher.doFinal(bytes); // javax.crypto.IllegalBlockSizeException
			return encodeBinaryUrlSafe(encrypted);
		} catch (GeneralSecurityException ex) {
			throw new RuntimeException(ex);
		}
	}

	public static byte[] decodeBinary(String base64) {
		return Base64.getDecoder().decode(base64);
	}

	public static String encodeBinary(byte[] bytes) {
		return Base64.getEncoder().encodeToString(bytes);
	}

	public static String decode(String base64) {
		byte[] bytes = decodeBinary(base64);
		return new String(bytes, StandardCharsets.UTF_8);
	}

	public static String encode(String s) {
		byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
		return encodeBinary(bytes);
	}

	public static byte[] decodeBinaryUrlSafe(String base64) {
		return Base64.getUrlDecoder().decode(base64);
	}

	public static String encodeBinaryUrlSafe(byte[] bytes) {
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	}

	public static String decodeUrlSafe(String base64) {
		byte[] bytes = decodeBinaryUrlSafe(base64);
		return new String(bytes, StandardCharsets.UTF_8);
	}

	public static String encodeUrlSafe(String s) {
		byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
		return encodeBinaryUrlSafe(bytes);
	}

	public static String timestampAsRfc3339() {
		OffsetDateTime odt = now();
		return toRfc3339(odt);
	}

	static OffsetDateTime fromRfc3339(String ts) {
		return OffsetDateTime.parse(ts);
	}

	static String toRfc3339(OffsetDateTime odt) {
		return odt.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}

	static OffsetDateTime now() {
		return OffsetDateTime.now(ZoneId.of("Asia/Seoul")).truncatedTo(ChronoUnit.SECONDS);
	}

	static long elapsedSeconds(OffsetDateTime odt) {
		OffsetDateTime now = now();
		return ChronoUnit.SECONDS.between(odt, now);
	}

	public static boolean expired(String ts) {
		OffsetDateTime odt = fromRfc3339(ts);
		long elapsed = elapsedSeconds(odt);
		return elapsed > TTL || elapsed < 0;
	}

	public static String uuid() {
		return UUID.randomUUID().toString();
	}
}