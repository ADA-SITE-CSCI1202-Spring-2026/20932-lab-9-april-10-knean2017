// 3. [PW] Generic Pair class
// a. Make a generic Pair class (like Map.Entry). Make necessary changes to avoid raw types.
// Test it.

public class GenericPair<T, U> {
    private T first;
    private U second;

    public GenericPair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public U getSecond() {
        return second;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public void setSecond(U second) {
        this.second = second;
    }

    @Override
    public String toString() {
        return "GenericPair{" +
                "first=" + first +
                ", second=" + second +
                '}';
    }
    
}
