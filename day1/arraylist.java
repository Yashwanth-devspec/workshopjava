import java.util.ArrayList;

public class arraylist{
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<Integer>();
        marks.add(10);
        marks.add(20);
        marks.add(30);
        marks.add(30);
        marks.add(40);
        System.out.println(marks);
        marks.add(4,99);
        System.out.println(marks);
        marks.remove(4);
        marks.remove(Integer.valueOf(40));
        System.out.println(marks);
        
    }
}