package Giris;
import java.util.Scanner;
//String Karşılaştırma
public class KullanıcıGirişi {
    public static void main(String[] args) {
        String userName, password;
        Scanner input = new Scanner(System.in);
        System.out.println("Kullanıcı Adınızı giriniz: ");
        userName=input.nextLine();
        System.out.println("Şifrenizi giriniz: ");
        password=input.nextLine();
        // String karşılaştırması userName == "admin" OLMAZ. Özel komutu .equal() kullanılmalı
        if(userName.equals("admin") && password.equals("123")){
            System.out.println("Başarı ile giriş yaptınız.");
        }
    }
}
