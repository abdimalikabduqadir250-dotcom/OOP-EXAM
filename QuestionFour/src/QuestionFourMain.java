// Immutable Element class
final class Element {
    private final int item;

    public Element(int item) {
        this.item = item;
    }

    public int getItem() {
        return item;
    }
}

// Immutable FuncList
final class FuncList {

    private final int head;
    private final FuncList tail;
    private final boolean isEmpty;

    // Empty list constructor
    public FuncList() {
        isEmpty = true;
        head = 0;
        tail = null;
    }

    // Private constructor
    private FuncList(int head, FuncList tail) {
        this.head = head;
        this.tail = tail;
        this.isEmpty = false;
    }

    // cons method
    public FuncList cons(int value) {
        return new FuncList(value, this);
    }

    public int head() {
        if(isEmpty) throw new RuntimeException("Empty list");
        return head;
    }

    public FuncList tail() {
        if(isEmpty) throw new RuntimeException("Empty list");
        return tail;
    }
}

public class QuestionFourMain {

    public static void main(String[] args) {

        FuncList list = new FuncList();
        list = list.cons(3);
        list = list.cons(2);
        list = list.cons(1);

        System.out.println("Head: " + list.head());
    }
}