
public class Produtos {

	String cor;
	float preco;
	
	// Construtor
	public Produtos(String c, float p){
		this.cor = c;
		this.preco= p;
	}
	
	public float getPreco(){
		return preco;
	}
	
	public String getColor(){
		return cor;
	}
	
	public void setCor(String color){
		this.cor = color;
	}
	
	public void setPreco(float price){
		this.preco = price;
	}
	
	
}
