import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Burç isimleri ve her ayın burç değişim tarihleri
        ArrayList<String> burclar = new ArrayList<>(Arrays.asList(
                "Oğlak", "Kova", "Balık", "Koç", "Boğa", "İkizler", "Yengeç",
                "Aslan", "Başak", "Terazi", "Akrep", "Yay"));
        ArrayList<Integer> gunSinirlari = new ArrayList<>(Arrays.asList(
                21, 19, 20, 20, 21, 22, 22, 22, 22, 22, 21, 21));

        // Kullanıcıdan ay ve gün al
        int ay = getValidMonth(input);
        int gun = getValidDay(input, ay);

        input.close(); // Kullanıcı giriş işlemini sonlandır.

        // Burcun hesaplanması
        String burc = calculateZodiacSign(ay, gun, burclar, gunSinirlari);
        System.out.println("Burcunuz: " + burc);
    }

    // Ay doğrulama metodu
    public static int getValidMonth(Scanner input) {
        int ay;
        while (true) {
            System.out.print("Doğduğunuz Ay (1-12): ");
            if (input.hasNextInt()) {
                ay = input.nextInt();
                if (ay >= 1 && ay <= 12) {
                    break;
                } else {
                    System.out.println("Ay 1 ile 12 arasında olmalıdır.");
                }
            } else {
                System.out.println("Geçersiz giriş. Lütfen bir sayı girin.");
                input.next(); // Hatalı girdiyi temizle.
            }
        }
        return ay;
    }

    // Gün doğrulama metodu
    public static int getValidDay(Scanner input, int ay) {
        int gun;
        while (true) {
            System.out.print("Doğduğunuz Gün (1-31): ");
            if (input.hasNextInt()) {
                gun = input.nextInt();
                if (isValidDay(ay, gun)) {
                    break;
                }
            } else {
                System.out.println("Geçersiz giriş. Lütfen bir sayı girin.");
                input.next(); // Hatalı girdiyi temizle.
            }
        }
        return gun;
    }

    // Gün geçerlilik kontrol metodu
    public static boolean isValidDay(int ay, int gun) {
        if (ay == 2) { // Şubat ayı kontrolü
            int maxGun = Year.isLeap(Year.now().getValue()) ? 29 : 28;
            if (gun < 1 || gun > maxGun) {
                System.out.println("Şubat ayı " + maxGun + " gün çekmektedir. Geçersiz giriş.");
                return false;
            }
        } else if (ay == 4 || ay == 6 || ay == 9 || ay == 11) { // 30 gün çeken aylar
            if (gun < 1 || gun > 30) {
                System.out.println("Bu ay 30 gün çekmektedir. Geçersiz giriş.");
                return false;
            }
        } else if (gun < 1 || gun > 31) { // Diğer aylar
            System.out.println("Geçersiz gün girişi.");
            return false;
        }
        return true;
    }

    // Burç hesaplama metodu
    public static String calculateZodiacSign(int ay, int gun, ArrayList<String> burclar, ArrayList<Integer> gunSinirlari) {
        int burcIndex = ay - 1;
        if (gun > gunSinirlari.get(burcIndex)) {
            burcIndex = (burcIndex + 1) % 12; // Bir sonraki burca geç (Aralık'tan sonra Oğlak'a döner)
        }
        return burclar.get(burcIndex);
    }
}




