import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tử số thứ nhất: ");
        int a = scanner.nextInt();
        System.out.print("Nhập mẫu số thứ nhất: ");
        int b = scanner.nextInt();

        System.out.print("Nhập tử số thứ hai: ");
        int c = scanner.nextInt();
        System.out.print("Nhập mẫu số thứ hai: ");
        int d = scanner.nextInt();

        //Tính tổng hai phân số a/b + c/d
        int tu_so = a*d + b*c;
        int mau_so = b*d;

        System.out.println("Tổng của hai phân số = " + tu_so + "/" + mau_so);
    }
}