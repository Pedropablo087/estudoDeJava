import java.util.Locale;

public class Program {
	
	public static void main (String[] args) {
		
		int y = 32;//escrita inteira	
		double x = 10.35784; //escrita double
		//para concatenar elementos - printf
		String nome = "Maria";
		int idade = 10;
		double renda = 3000.0;
		//
		
		//println: quando só precisa exibir informações rapidamente, sem formatação especial.
		//printf: quando quer controlar o formato da saída (número de casas decimais, alinhamento, largura de campos etc.)
		
		System.out.print("Olá mundo!");//saida sem quebra
		System.out.println("bom dia!");//saida com quebra
		System.out.println(y);//saida inteira
		System.out.println(x);//saida double
		System.out.printf("%.2f%n",x);//saida double com duas casas decimais dps da virgula
		System.out.printf("%.4f%n",x);//saida double com quatro casas decimais dps da virgula
		
		Locale.setDefault(Locale.US); //para saida sair com "."
		System.out.printf("%.4f%n",x);//para saida sair com "."
		
		System.out.println("Resultado = " + x + " Metros ");//saida para concatenar elementos print e println
		System.out.printf("Resultado = %.2f metros%n", x);//saida para concatenar elementos printf
		
		System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n", nome, idade, renda);//para concatenar elementos - printf
		
	}
}
