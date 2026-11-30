import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // 1-е завдання
        ArrayList<String> colors = new ArrayList<String>();
        colors.add("Green");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Purple");
        colors.add("Azure");
        System.out.println(colors);

        // 2-е завдання
        for(int i=0; i<colors.size(); i++){
            System.out.println(colors.get(i));
        }

        // 3-є завдання
        colors.add(0, "Velvet");
        System.out.println(colors);

        //4-е завдання
        Scanner console = new Scanner(System.in);
        Integer K=console.nextInt();
        if(K<colors.size()){
            System.out.println(colors.get(K));

        }

        //5-е завдання
        colors.set(3, "White");
        for(int i=0; i<colors.size(); i++) {
            System.out.print(colors.get(i)+" ");
        }

        //6-е завдання
        colors.remove(2);
        System.out.println(colors);

        //7-е завдання
        System.out.println(colors.contains("Green"));
        String a=console.next();
        System.out.println(colors.contains(a));

        //8-е завдання
        Collections.sort(colors);
        System.out.println(colors);

        //9-е завдання
        ArrayList colors2=(ArrayList)colors.clone();

        colors2.add("White");
        System.out.println(colors);
        System.out.println(colors2);

        //10-е завдання
        Collections.reverse(colors2);
        System.out.println(colors2);

        //11-е завдання
        System.out.println(colors.equals(colors2));

        //12-е завдання
        System.out.println("Список порожній "+colors.isEmpty());

        //13-е завдання
        colors.clear();
        System.out.println("Список порожній "+colors.isEmpty());

        // 14-е завдання
        colors.add("Brown");
        colors.add("Yellow");
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");

        // 15-е завдання
        colors.trimToSize();

        System.out.println(colors);
        System.out.println(colors2);

    }

}
