import java.util.Scanner;

public class ДЗ3 {
    public static void main1(String[] args) {
        // F = C * 1.8 + 32
        System.out.println("Введите температуру по цельсию: ");
        Scanner scanner = new Scanner(System.in);
        int temp = scanner.nextInt();

        System.out.println((temp * 1.8 + 32) + " фаренгейта");

    }
    // Конвертер валют пропущен так как он уж совсем тупой был у автора, там он тупо
    // в sout все прописывал а не как положено черз строку ввод от пользователя и тд и тп
}
