package ArrayMappingTask;

import com.sun.org.apache.xml.internal.utils.QName;

import java.util.List;
import java.util.function.Function;

public class Squaring implements Function<Number, Number> {


    @Override
    public Number apply(Number number) {
        if (number == null){
            return null;
        }
        return Math.sqrt((Double)number);
    }
}
