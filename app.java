import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(">>CHUYỂN ĐỔI TIỀN TỆ<<");
        System.out.println("++------------------++");
        System.out.println("|1. VNĐ -> USD       |");
        System.out.println("|2. VNĐ -> Yên       |");
        System.out.println("|3. USD -> VNĐ       |");
        System.out.println("|4. Yên -> VNĐ       |");
        System.out.println("|5. Yên -> USD       |");
        System.out.println("|6. USD -> Yên       |");
        System.out.println("++------------------++");
        System.out.println("Nhập vào tiền VNĐ: ");
        double vnd = scanner.nextDouble();
        System.out.println("Nhập vào tiền USD: ");
        double usd = scanner.nextDouble();
        System.out.println("Nhập vào tiền Yên: ");
        double yen = scanner.nextDouble();
        double vndtousd = vnd/26000;
        double usdtovnd = usd * 26000;
        double yendtovnd = yen * 177.14;
        double vndtoyen = vnd / 177.14;
        double yentousd = yen / 148;
        double usdtoyen = usd * 148;
        int choose = scanner.nextInt();
        switch (choose) {
            case 1:
                System.out.println("Tiền USD: "+ vndtousd);
                break;
            case 2:
                System.out.println(" Tiền Yên: "+ vndtoyen);
                break;
            case 3:
                System.out.println("Tiền VND: "+ usdtovnd);
                break;
            case 4:
                System.out.println("Tiền VND: "+yendtovnd);
                break;
            case 5:
                System.out.println("Tiền USD: "+ yentousd);
                break;
            case 6:
                System.out.println("Tiền Yên: "+ usdtoyen);
                break;
        }
    }
}
