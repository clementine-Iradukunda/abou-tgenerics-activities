package firstquestion;

public class Container<T> {

    // Private field of type T
    private T value;

    // Save value
    public void save(T value) {
        this.value = value;
    }

    // Retrieve value
    public T retrieve() {
        return value;
    }
}