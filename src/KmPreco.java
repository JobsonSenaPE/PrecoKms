
import java.util.Scanner;
import java.util.Locale;
public class KmPreco {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner scan = new Scanner(System.in);

        double km = 0;
        double precokm = 0;



        System.out.println("Quantos kms tem sua viagem?");
        km = scan.nextDouble();

        if(km <=200) {
            precokm = (km*0.5);
            System.out.printf("O valor da viagem é de %f", precokm);
        }else {
            precokm = (km*0.45);
            System.out.printf("O valor da viagem é de %f", precokm);
        }






    }

}
