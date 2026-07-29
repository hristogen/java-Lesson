import java.util.Scanner;

public class ДЗ4 {
    public static void main1(String[] args) {
        int a = 5;
        int b = 10;
        int третьяПеременная = 15;
        int четвертаяПеременная = 20;
        int пятаяПеременная = 25;
        String text = "какой то текст";
        char index1 = 't';
        char index2 = 'T';
        int ten = 10;
        double r = 3.14;
        System.out.println(a + "\n" + b + "\n" + третьяПеременная + "\n" + четвертаяПеременная +
                "\n" + пятаяПеременная + "\n" + text + "\n" + index1 + "\n" + index2 + "\n" + ten + "\n" + r);
    }

    public static void main2(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Калькулятор суммы чисел");
        System.out.println("введите первое число ");
        double ввод = scan.nextDouble();
        System.out.println("введите второе число ");
        double ввод1 = scan.nextDouble();

        System.out.println(ввод + "+" + ввод1 + "=" + (ввод + ввод1));

        System.out.println("калькулятор разности чисел");
        System.out.println("введите первое число ");
        double а = scan.nextDouble();
        System.out.println("введите второе число ");
        double б = scan.nextDouble();

        System.out.println(а + "-" + б + "=" + (а - б));

        System.out.println("калькулятор разности чисел");
        System.out.println("введите первое число ");
        double с = scan.nextDouble();
        System.out.println("введите второе число ");
        double д = scan.nextDouble();

        System.out.println(с + "/" + д + "=" + (с / д));


    }

    public static void main3(String[] args) {
        // F = C * 1.8 + 32
        System.out.println("Введите температуру по цельсию: ");
        Scanner scanner = new Scanner(System.in);
        double ввод = scanner.nextDouble();
        int темп = 32; double коэф = 1.8;
        // в дз было услвие, без магических цифр (это значит что каждому значению нужно присвоить переенную
        // и назвать ее соответствующе, например температура, чтоб потом через месяца не разбираться что это за число
        System.out.println((ввод * коэф + темп) + " фаренгейта");


    }

    public static void main(String[] args) {

        System.out.println("Конвертер валют");
        Scanner scan = new Scanner(System.in);

        System.out.println("введите количество рублей: ");
        double ввод = scan.nextDouble();

        System.out.println("Введите актуальный курс евро: ");
        double ввод1 = scan.nextDouble();
        System.out.println(ввод + " рублей это " + ввод * (1 / ввод1) + " евро");

        System.out.println("Введите актуальный курс доллара: ");
        double ввод2 = scan.nextDouble();
        System.out.println(ввод + " рублей это " + ввод * (1 / ввод2) + " доллара");
    }


}
