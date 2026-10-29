// для того чтоб усложнить программы нужны алгоритмы ветвления (условия)
// логические (условные) операторы это > < == >= <= != (выдает true или false)
// boolean логический тип данных


import java.util.Scanner;

public class условныеОператорыАлгоритмВетвления6 {
    public static void main1(String[] args) {
        Scanner scan = new Scanner(System.in);


        int ввод = scan.nextInt();

        if (ввод > 5) {
            System.out.println("верно");
        } else {
            System.out.println("не верно");
        }
    }

    public static void main2(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("первая:");
        int ввод = scan.nextInt();
        System.out.println("вторая:");
        int ввод1 = scan.nextInt();


        if (ввод > 5 && ввод1 < 5) { //если несколько выражений проверяются в одном условии (ввод и ввод1) то
            //нам нужны две новые конструкции и &&, или ||
            System.out.println("да");
        }
        if (ввод < 5 && ввод1 < 5) {
            System.out.println("нет");
            // оператор && сработает только тогда когда оба условия буду тру (ввод > 5 && ввод1 < 5)
            // если хоть одно из значений (значения могут быть лбыми, сложение вычитание сравнение и тд)
            // будет фолс то не сработает
            // а или || если хотя бы один будет тру то сработает

        }
        if (ввод>5 && (ввод1<5 || ввод<5)){
            System.out.println("красота");

        }

    }

    public static void main(String[] args) {
        // есть связанные и несвязанные условия

        // это несвязанные условия (тоесть какождое условие единолично, и выполняться будут все условия если для этого будут соответсвовать
        // логические операторы сравнения и заданные значения. те если все условия будут требовать чтоб "а" было <=3 <=6 <=8 а мы введем 10 то сработают все условия
        // и выведятся все три результата)
        int a = new Scanner(System.in).nextInt();
        if (a >= 5){
            System.out.println("5");
        }
        if (a >= 6){
            System.out.println("6");
        }
        if (a >=7){
            System.out.println("7");
        }

        // здесь связанные условия (это когда выбирается из множества условий одно которое сработало)
        // тоесть тут есть один иф и внутри него много елсеиф и перебирая их оказывается тру только один а остальные отсекаются
        int b = new Scanner(System.in).nextInt();
        if (b == 5){
            System.out.println("5");
        } else if (b == 6) {
            System.out.println("6");
        } else if (b == 7) {
            System.out.println("7");
        } else {
            System.out.println("N/A");
        }

    }

    public static void main4(String[] args) {
        int twix = 77;
        int mars = 81;
        int snikers = 90;
        int water = 55;

        System.out.println("введите количество денег");
        int money = new Scanner(System.in).nextInt();
        if (money >= twix){
            System.out.println("buy twix");
        }else if (money >= mars) {
            System.out.println("buy mars");
        }else if (money >= snikers) {
            System.out.println("buy snikers");
        }else if (money >= water) {
            System.out.println("buy water");
        }else {
            System.out.println("не хватает денег");
        }
        //в данном случае условия связаны поэтому при вводе 100 мы сможем купить только твикс
        //хотя по факту нам доступны и марс и сникерс



    }
    // чтоб мы видели и сколько пользователь ввел денег и и какие товары может себе позволить
    // надо что то среднее и связанное и несвязанные одновременно
    // переменная flag ↓
    boolean isCanBuy = false;
    public static void main3(String[] args) {
        int twix = 77;
        int mars = 81;
        int snikers = 90;
        int water = 55;

        boolean isCanBuy = false; // переменные булеан принято называть с приставкой is (правила хорощего тона)
        System.out.println("введите количество денег");
        int money = new Scanner(System.in).nextInt();
        if (money >= twix){
            System.out.println("buy twix");
            isCanBuy = true;
            if (money % 3 == 0){
                System.out.println("вы выйграли 100 рублей");
            } // это вложенные условия в условии основном
        }
        if (money >= mars) {
            System.out.println("buy mars");
            isCanBuy = true;
        }
        if (money >= snikers) {
            System.out.println("buy snikers");
            isCanBuy = true;
        }
        if (money >= water) {
            System.out.println("buy water");
            isCanBuy = true;
        }
        else {
            System.out.println("не хватает денег");
        }
    }
    // получается что через эту переменную flag (boolean isCanBuy = false;) мы смогли связать несвязанные условия
}

