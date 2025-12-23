import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner in = new Scanner(System.in);
//        list.add(10);
//        list.add(11);
//        list.add(12);
//        list.add(13);
//        list.add(14);
//        list.add(15);
//        System.out.println(list);
//        list.set(0,9);
//        System.out.println(list);
//        list.remove(2);
//        System.out.println(list);
//        System.out.println(list.contains(150));

        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }
        for (int i = 0; i < 5; i++) {
            System.out.println(list.get(i));
        }
//        System.out.println(list);
    ArrayList<String> name = new ArrayList<>();
    String naMe = in.next();
//    naMe.add("suraj");

    }
}
