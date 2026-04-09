public class MyArrayList {
    private String[] data = new String[10];
    private int size = 0;

    public void add(String value) {
        if (size == data.length) {
            resize();
        }
        data[size++] = value;
    }

    public void add(int index, String value) {
        if (index < 0 || index > size) {
            throw new MyException("Невірний індекс");
        }

        if (size == data.length) {
            resize();
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = value;
        size++;
    }

    public void addFirst(String value) {
        add(0, value);
    }

    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new MyException("Невірний індекс");
        }
        return data[index];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return data.length;
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new MyException("Невірний індекс");
        }

        String removed = data[index];

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    private void resize() {
        String[] newArr = new String[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newArr[i] = data[i];
        }
        data = newArr;
    }
}