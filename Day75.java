import java.util.Scanner;

public class Day75 {

    public static void main(String[] args) {
        Scanner n =  new Scanner(System.in);
        System.out.print("masukkan motivasi: ");
        String k = n.nextLine();
        
        int angka = k.length();
        System.out.println(angka);
        
        String kata = k.toUpperCase();
        System.out.println(kata);
        
        String kalimat = k.toLowerCase();
        System.out.println(kalimat);
        
        
    }
    
}
