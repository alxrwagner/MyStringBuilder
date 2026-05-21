package ArrayMappingTask;

import java.lang.reflect.Array;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {

    }

    public <T extends Number> T[] arrayMapping(T[] array, Function<T, T> func){
        T[] newArray = (T[]) Array.newInstance(array.getClass().componentType(), array.length);

        for (int i = 0; i < array.length; i++) {
            newArray[i] = func.apply(array[i]);
        }

        return newArray;
    }
}
