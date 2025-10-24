public class CalculoMedia09 {
    public static void main(String[] args) {
         
          double nota1 = 8.5;
        double nota2 = 9.0;
        double nota3 = 9.5;

        double media = (nota1 + nota2 + nota3)/3;

        if (media >=7) {
            System.out.println("Aprovado");
        }
        else{
            System.out.println("Reprovado");
        }
        
    }
}
