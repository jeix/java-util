import s.Endec;
import s.Pair;

public class Try {

	private static final String CID = "ABCDE";
	private static final String SID = "5cefca01-ca6a-480b-a9b1-1cbd145e5f27";
	private static final String TS = Endec.timestampAsRfc3339();
	private static final String TS_EXPIRED = "2026-12-24T13:01:00+09:00";

	private static final String KEY = "ABCDE^5cefca01-ca6a-480b-a9b1-1cbd145e5f27^2026-12-25T13:15:07+09:00";
	private static final String GRAM = "HLY7riNLC6YKwVAkJw39o-eJvwxCWWYwpRTveib3foAhukgoZlea3vptgDPyqaU3FxwOOFh4DNZ-Hb3ssaGglxX8_A3wjtxooUyKdJrgRm1eiqfhHoUXff2K9JU08EUTP5jR-F906HQiaL3axkMzomL_PSVpNjlTz7zgkLmxWR24LwV6C0LZkBiyNCPPlzbraRtbwnLk9-RF_TMO_ae6dLQZ7bBGJDbZGoAfEuGZAaLvQmitONhGY8GJA5JBnB5fzYB7RcsQTiA6OirDUs-tcjjoWry5ARb8RmmZwU91V94lRw-s81Iu-snSM7tHXc6f8cPw3gWQf4C_A27f2YUfBA";

	private static final String PRK = "MIIEvwIBADANBgkqhkiG9w0BAQEFAASCBKkwggSlAgEAAoIBAQC+pW1ODdw1W5dt0oXFziArJkCkSRvJfknpH+t1xS3PcVBZ1GlDdD87Hc2AOLbURKwh7WJnu0ztSrE6189TReKZnHtMPQO1PQGQsbWss+hi8nP9juV0zUdMX9kietSZshQ6PeCDoWFU0k/fEmmUSsmo3Gl4F3K/xL2QkBxnoFG9wSsjLf/HscNhPoL+hZeLGjkgW+lvSoI91ZTlhuh3sdCag/0HVVB7X4hQ3syu9E2QBjG3eyW9AR8Gupjep416QLGhOtc20AMCNvdkrX2Q4amBZfz/k1wTMKqNqWkfIMJqZw/1Z6Ep1wymWvwCPy2/usq1iARXC/vPp8ttcItvXcKpAgMBAAECggEAGcTtlefctJ+pQ9B5gYe/pGV6xloVdfJqlibY4mXhL9GOvV2vTs1XQKviG6tO1zljFQDr1L6mAsseUqhaH1TqcL4Mkn0K08QnwoGq32nAByPjlsnqbRPUR9gK1xTISPAfuNGlV9WH/PmijzIDcGZ9hKQqY2+z9ITo5LH+DOnIMsA+QmM8EzC9EdURW8tLMNFw7k2Jga60a4hXSlH9JWig2boUc+aw5mrzQL7CFEYMau7HOuzm7mAeon4qDfaUqPX8Wt4GLuFZme18Mzxvw0b7eJwOVGYSn+cu5WSyBBZkP/bzleT3aWPUW6w2GV5nL66fWlSrwEjKhr5jt0JI976EawKBgQDSEbuLgAHgZJyLEMAKDLVZYKT+MEL9cUV0u6n3T5QqDU9gWU94+aUUURaJj5I5JyzrFQEQ4Eve1skn7tXEwmkd6QictNRmALZaBmU4YqTVoVnCyer/Hm9Ge1vyQ6JMOu46lOCpp7udQVOK07cepDlwja9qxj1pLAYncadYOLIUOwKBgQDoVIV4gFzs1tulG9xiGVTFK10Mls2pD2muT+LEHvJsyX2MIsFfMqphZaonnCoY47Edx8RXUkRQXgrim0WqKA1Kb7i1KDF+4qLQEJkv2N0MwoMtNNnwNenPyiANbSk6t0L6qTTIxMFZtL6Q4aVrKX9xn3FtxVRLAzPBCXgwrx8KawKBgQC3s7gdKuj5MSLQXeqCH1Drgx9mBhBfEBIcHgxpcFbyW0dhy1g7Q5z/4lViIIJPppmaTnjrKCpRCeVJHYwlD5nbBTF50Iy5UsAkg9k6cNES3JHhTLBLP3Mx4KiseEbSgOpZol3BHyRrRXhoO/K0QgrVCaIwLoH/mfcbwUEFXjckhwKBgQDhipv//W04puSYBtINkdXPi2dLf2KsCsBnbjoQdpKVtY1h66OZzU/GObHTvjDH9NLOvE4JD14uPv2GO4KHy1YLuyWvCBP0wAOaxWJRJtCBQJuj2TjxjwUqqWgwYJaz35DwUi9h8FBby7FsaQHzZFfKcCTnkbdhEvy9G3pImNkjfQKBgQCebAt+Gm7HU+CBCI/hDuFd1Y9XRWe1qgGaELn4P6rHIUwMJ7bfZRDd0VE4YxZ4y6tnr8ETGqEfI6qt/JUczhW40wvm7jsBtqcVygIHL6bQZvoc48T1M449pmShucE6C+2UyV5Xz1qkmSt3/AtFw4p4L8h3N4m1uwJ4dkoY0XBtiA==";
	private static final String PUK = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvqVtTg3cNVuXbdKFxc4gKyZApEkbyX5J6R/rdcUtz3FQWdRpQ3Q/Ox3NgDi21ESsIe1iZ7tM7UqxOtfPU0XimZx7TD0DtT0BkLG1rLPoYvJz/Y7ldM1HTF/ZInrUmbIUOj3gg6FhVNJP3xJplErJqNxpeBdyv8S9kJAcZ6BRvcErIy3/x7HDYT6C/oWXixo5IFvpb0qCPdWU5Ybod7HQmoP9B1VQe1+IUN7MrvRNkAYxt3slvQEfBrqY3qeNekCxoTrXNtADAjb3ZK19kOGpgWX8/5NcEzCqjalpHyDCamcP9WehKdcMplr8Aj8tv7rKtYgEVwv7z6fLbXCLb13CqQIDAQAB";

	public static void main(String[] args) {

		int argc = args.length;
		if (argc == 0) return;

		String _step = args[0];
		Integer step = Integer.valueOf(_step);

		if (0 == step) {
			String uuid = Endec.uuid();
			Pair<String,String> pair = Endec.generateKeyPair();
			String prk = pair.ord1();
			String puk = pair.ord2();
			System.out.println("uuid=" + uuid);
			System.out.println("prk=" + prk);
			System.out.println("puk=" + puk);
		}

		if (1 == step) {
			String cid = argc > 1 ? args[1] : CID;
			String sid = argc > 2 ? args[2] : SID;
			String ts = argc > 3 ? args[3] : TS;
			String key = "%s^%s^%s".formatted(cid, sid, ts);
			//String key = new StringBuffer().append(cid).append("^").append(sid).append("^").append(ts).toString();
			String gram = Endec.encrypt(key, PUK);
			System.out.println("key=" + key);
			System.out.println("gram=" + gram);
		}

		if (2 == step) {
			String expectedKey = argc > 1 ? args[1] : KEY;
			String gram = argc > 2 ? args[2] : GRAM;
			String key = Endec.decrypt(gram, PRK);
			if (!key.equals(expectedKey)) {
				System.err.println(" expedted=" + expectedKey);
				System.err.println("decrypted=" + key);
				return;
			}
			String[] parts = key.split("\\^");
			String cid = parts[0];
			String sid = parts[1];
			String ts = parts[2];
			boolean expired = Endec.expired(ts);
			System.out.println("key=" + key);
			System.out.println("cid=" + cid);
			System.out.println("sid=" + sid);
			System.out.println("ts=" + ts + (expired ? " Expired" : ""));
		}
	}
}