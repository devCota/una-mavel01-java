import java.util.Sacanner
public class Alistamento {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite o nome do(a) recruta: ");
    String nome = scanner.nextline()
    System.out.println("Olá " + nome + "!");
    System.out.println("Digite o nome do(a) recruta: ");
    double peso = scanner.nextDouble();
    System.out.println("Seu peso é " + peso + "kg" );
    
    if (peso > 50){
      System.out.println("Você esta abaixo do peso ideal para o alisatamento");  
    } else if(peso >= 50 && peso <= 100){
      System.out.println("Você esta dentro do peso ideal para o alistamento");
    } else {
      System.out.println("Você esta acima do peso ideal para o alistamento");
    }
    system.close()
  }
}
