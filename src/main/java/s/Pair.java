package s;

public final class Pair<T, U> {
	private final T cat;
	private final U dog;
	private Pair(T cat, U dog) {
		this.cat = cat;
		this.dog = dog;
	}
	public static <T, U> Pair<T, U> of(T cat, U dog) {
		return new Pair<>(cat, dog);
	}
	public T ord1() {
		return cat;
	}
	public U ord2() {
		return dog;
	}
	@Override
	public String toString() {
		return "(" + cat + ", " + dog + ")";
	}
}