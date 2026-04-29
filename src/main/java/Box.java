import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Box<T extends Number & Comparable<T> & Serializable> {
    private T[] array;

    public Box(T... array) {
        this.array = array;
    }

    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }

    public double avg() {
        double result = 0;

        for (T element : array) {
            result += ((Number) element).doubleValue();
        }
        return result / array.length;
    }

    public int compare(Box<?> another) {

        if (avg() > another.avg()) {
            return 1;
        } else if (avg() == another.avg()) {
            return 0;
        } else {
            return -1;
        }
    }


    public static void metod(List<? extends Number> numbers) {

    }

    public static <U> U getFirstElement(List<U> list) { // <U> говорит о том, что метод параметризирован, второй U о том, что такой параметр возвращает. Буква может быть любая
        return list.get(0);
        // Мы не можем передать Object т.к. List Object не наследуется от List Integer или List Float, а мы можем передавать разные коллекции, вместо этого параметризируем
    }

    public static <U> void transfer(List<? extends U> scr, List<? super U> dst) { // ? extends U> - коллекция может быть типом U либо её наследником, <? super U> коллекция может быть типом U ибо её родителем
        dst.addAll(scr); // метод копирует элементы из одной коллекции(scr) в другую (dst)
        scr.clear();

    }
}

