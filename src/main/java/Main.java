// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.until.Scanner;
public class Main {
  public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
    System.out.println("Podaj liczbę a:");
    double a = scanner.nextDouble();
    System.out.println("Podaj liczbę b:");
    double b = scanner.nextDouble();
    System.out.println("Podaj liczbę c:");
    double c = scanner.nextDouble();
    double suma=a+b+c;
    System.out.println("Suma liczb:"+suma);
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}