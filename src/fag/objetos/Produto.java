package fag.objetos;

public class Produto {

	private String nome;
	private int quantidade;
	private double preco;
	private double valorTotal;

	
	
	public Produto() {
		
	}


	public Produto(String nome, int quantidade, double preco, double valorTotal) {
		
		setNome(nome);
		setQuantidade(quantidade);
		setPreco(preco);
		setValorTotal(valorTotal);
	}


	public boolean vender(int quantidade)
	{
		if (quantidade > 0 && quantidade <= this.quantidade)
		{
			
			this.quantidade -= quantidade;
			this.valorTotal = this.preco * this.quantidade;
			return true;
		}
		return false;
	}
	

	
	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		if (nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}


	public int getQuantidade() {
		return quantidade;
	}


	public void setQuantidade(int quantidade) {
		if(quantidade > 0)
		{
			this.quantidade = quantidade;
		}
	}


	public double getValorTotal() {
		return valorTotal;
	}


	public void setValorTotal(double valorTotal) {
		this.valorTotal = valorTotal;
	}


	public double getPreco() {
		return this.preco;
	}


	public void setPreco(double preco) {
		if(preco > 0.0 )
		{
			this.preco = preco;
		}
	}
	
	



	public void mostrarProduto() {
	        System.out.printf("Produto: %s | quantidade: %d | preço: %.2f | Valor total: %.2f\n",
	        		nome, quantidade, preco, valorTotal);
	    }


	@Override
	public String toString() {
		return "Produto [nome=" + nome + ", quantidade=" + quantidade + ", preco=" + preco + "]";
	}



	
	
	

}
