//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.print("Home work 6!");

        //Задание 1//
        System.out.println(" ");
        System.out.println("Задание 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }

        //Задание 2//
        System.out.println(" ");
        System.out.println("Задание 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println("i = " + i);
        }

        //Задание 3//
        System.out.println(" ");
        System.out.println("Задание 3");
        for (int i = 0; i <= 17 ; i = i + 2) {
            System.out.println("i = " + i);
        }

        //Задание 4//
        System.out.println(" ");
        System.out.println("Задание 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println("i = " + i);
        }

        //Задание 5//
        System.out.println(" ");
        System.out.println("Задание 5");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }

        //Задание 6//
        System.out.println(" ");
        System.out.println("Задание 6");
        for (int i = 7; i < 100; i = i + 7) {
            System.out.println(i);
        }

        //Задание 7//
        System.out.println(" ");
        System.out.println("Задание 7");
        for (int i = 2; i < 1000; i = i * 2) {
            System.out.println(i);
        }

        //Задание 8//
        System.out.println(" ");
        System.out.println("Задание 8");
        int salary = 29_000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + salary;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей.");
        }

        //Задание 9//
        System.out.println(" ");
        System.out.println("Задание 9");
        int salary1 = 29_000;
        int total1 = 0;
        for (int i = 1; i <= 12; i++) {
            total1 = total1 + total1 / 100;
            total1 = total1 + salary1;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total1 + " рублей.");
        }

        //Задание 10//
        System.out.println(" ");
        System.out.println("Задание 10");
        for (int i = 1; i <= 10; i++) {
            int w = i * 2;
            System.out.println("2 * " + i + " = " + w);
        }



    }
}