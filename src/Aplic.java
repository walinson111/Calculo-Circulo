
import java.util.Scanner;

/**
 *
 * @author aluno
 */
public class Aplic {
    public static void main(String[] args) {
        int opcao;
        double medRaio;
        Circulo objCirc;
        Scanner entrada;
        
        entrada = new Scanner(System.in);
        System.out.println("Digite o raio do circulo: ");
        medRaio = entrada.nextDouble();
        
        objCirc = new Circulo();
        objCirc.setRaio(medRaio);
        
        do{
            System.out.println("1 - Consultar area circulo: ");
            System.out.println("2 - Consultar perimetro circulo: ");
            System.out.println("3 - Consultar diametro circulo: ");
            System.out.println("4 - Encerrar");
            System.out.println("\n\t\tDigite a opcao: ");
            opcao = entrada.nextInt();
            
            if(opcao == 1){
                System.out.println("A area do circulo é: " + objCirc.calcArea());
            }
            else if(opcao == 2){
                System.out.println("O perimetro do raio é: " + objCirc.calcPerimetro());
            }
            else if(opcao == 3){
                System.out.println("O diametro do circulo é: " + objCirc.calcDiametro());
            }
            
        }while(opcao < 4);
    }
    
}
