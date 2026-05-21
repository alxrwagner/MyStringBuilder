import java.util.Stack;

public class CustomStringBuilder {
    int count;
    char[] value;

    private final Stack<Snapshot> history = new Stack<>();

    public CustomStringBuilder() {
        this.count = 0;
        this.value = new char[16];
    }

    public CustomStringBuilder append(String str){
        history.push(new Snapshot(this.value, this.count));

        if (str == null){
            str = "null";
        }
        int strLength = str.length();
        ensureCapacity(count = strLength);
        str.getChars(0, strLength, value, count);
        count += strLength;

        return this;
    }

    private void ensureCapacity(int minCapacity){
        if (minCapacity - value.length > 0){
            int newCapacity = value.length * 2 +2;
            if (newCapacity - minCapacity < 0){
                newCapacity = minCapacity;
            }

            char[] newValue = new char[newCapacity];
            System.arraycopy(value, 0, newValue, 0, count);
            value = newValue;
        }

    }

    public CustomStringBuilder undo(){
        if (history.isEmpty()){
            System.out.println("The history is empty");
            return this;
        }

        Snapshot snapshot= history.pop();
        this.value = snapshot.getValue();
        this.count = snapshot.getCount();

        return this;
    }

}
