package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Produto;

public class Princiapl {
	
	static Scanner sc = new Scanner(System.in);
	static List<Produto> armazem = new ArrayList<>();
	static int notasCinquenta = 5;
	static int notasVinte = 5;
	static int notasDez = 5;
	static double saldoCaixa = 400.00;

	
	public static void main(String[] args) {
		
		Menu();
	}
		
	
	
	public static void exibirCaixa() {
	    System.out.println("\n  Saldo do caixa:");
	    System.out.println("Saldo total: R$ " + saldoCaixa);
	    System.out.println("Notas disponíveis:");
	    System.out.println("50: " + notasCinquenta);
	    System.out.println("20: " + notasVinte);
	    System.out.println("10: " + notasDez);
	}

	
	
	public static void reailizarVenda()
	{
				    

		    if (armazem.isEmpty()) {
		        System.out.println("Nenhum produto disponível!");
		        return;
		    }

		    System.out.println("Escolha o número do produto:");
		    int numVenda = sc.nextInt() - 1;

		    if (numVenda < 0 || numVenda >= armazem.size()) {
		        System.out.println("Produto inválido!");
		        return;
		    }

		    Produto p = armazem.get(numVenda);

		    System.out.println("Quantidade desejada:");
		    int quantidade = sc.nextInt();

		    if (quantidade <= 0 || quantidade > p.getQuantidade()) {
		        System.out.println("Estoque insuficiente!");
		        return;
		    }

		    double totalCompra = quantidade * p.getPreco();
		    System.out.printf("Total da compra: R$ %.2f\n", totalCompra);

		    System.out.println("Quanto o cliente vai pagar?");
		    double pagamento = sc.nextDouble();

		    if (pagamento < totalCompra) {
		        System.out.println("Pagamento insuficiente!");
		        return;
		    }

		    double troco = pagamento - totalCompra;
		    System.out.printf("Troco: R$ %.2f\n", troco);

		    int trocoRestante = (int) troco;

		    int usar50 = Math.min(trocoRestante / 50, notasCinquenta);
		    trocoRestante -= usar50 * 50;

		    int usar20 = Math.min(trocoRestante / 20, notasVinte);
		    trocoRestante -= usar20 * 20;

		    int usar10 = Math.min(trocoRestante / 10, notasDez);
		    trocoRestante -= usar10 * 10;

		    if (trocoRestante > 0) {
		        System.out.println("Caixa não possui notas suficientes para troco!");
		        return;
		    }

		   
		    p.vender(quantidade);
		    saldoCaixa += totalCompra;
		    saldoCaixa -= troco;
		    
		    
		    notasCinquenta -= usar50;
		    notasVinte -= usar20;
		    notasDez -= usar10;

		    System.out.println("\n✅ Venda realizada com sucesso!");
		    System.out.println("Notas devolvidas:");
		    System.out.println("50: " + usar50);
		    System.out.println("20: " + usar20);
		    System.out.println("10: " + usar10);
		}

		
	
	
	
	public static void listarProduto()
	{
		System.out.println("A listagem de todos os produtos no armazem: \n");
		if(armazem.isEmpty())
		{
			System.out.println("Nenhum produto cadastrado ainda!");
		}
		else
		{
			for(int i = 0; i <armazem.size(); i ++)
			{
				System.out.printf("Produto " + (i + 1 ) + ": ");
				armazem.get(i).mostrarProduto();
				
			}
		}
	}
	
	public static void cadastrarProduto( )
	{
		System.out.println("Digite o nome do produto: ");
		String nome = sc.nextLine();
		System.out.println("Digite a quantidade em estoque:");
		int quantidade = sc.nextInt();
		sc.nextLine();
		System.out.println("Qual o preço do produto ? ");
		double preco = sc.nextDouble();
		double valorTotal = preco * quantidade;
		
		Produto novoProduto = new Produto(nome, quantidade, preco, valorTotal);
		armazem.add(novoProduto);
		
		}
	
	public static void Menu()
	 {
		int opcao;
		
		do {	
			System.out.println("01 - Cadastrar produtos:");
			System.out.println("-----------------------");
			System.out.println("02 - Listar produtos:");
			System.out.println("-----------------------");
			System.out.println("03 - Realizar venda:");
			System.out.println("-----------------------");
			System.out.println("04 - Exibir saldo do caixa e quantidade de notas:");
			System.out.println("-----------------------");
			System.out.println("05 - Sair");
			opcao = sc.nextInt();
			sc.nextLine();
		switch (opcao)
			{
			case 1:
				cadastrarProduto();
				
				break;
			case 2:
				listarProduto();
				break;
			case 3:
				reailizarVenda();
				break;
			case 4:
				exibirCaixa();
				break;
			case 5:
				System.out.println("Encerrando programa");
				break;
			default:
				System.out.println("Opção invalida!");
				
				
			}
						
		 }	
		
		while( opcao != 5);	
			
	}
	
}
