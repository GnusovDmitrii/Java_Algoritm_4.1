public class LinkedStack {
    private Node tail; // ссылка на верхний (последний добавленный) узел
    private int size;  // количество элементов в стеке

    /** Добавление элемента в стек */
    public void push(int value) {
        Node node = new Node(value);
        if (tail != null) {
            node.setPrev(tail); // связываем новый узел с текущим верхним
        }
        tail = node;           // новый узел становится верхним
        size++;
    }

    /** Удаление и возврат верхнего элемента стека */
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        int value = tail.getValue();    // сохраняем значение верхнего узла
        tail = tail.getPrev();       // перемещаем верхний узел на предыдущий
        size--;
        return value;
    }

    /** Возвращает текущий размер стека */
    public int getSize() {
        return size;
    }

    /** Проверяет, пуст ли стек */
    public boolean isEmpty() {
        return tail == null;
    }

    /** Строковое представление стека (как в примерах) */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "EMPTY";
        }

        StringBuilder sb = new StringBuilder();
        Node current = tail;

        while (current != null) {
            sb.append(current.getValue());
            if (current.getPrev() != null) {
                sb.append(" -> ");
            }
            current = current.getPrev();
        }

        return sb.toString();
    }
}
