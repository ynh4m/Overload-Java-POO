package sobrecarga;

public class Empregados {
	private String nome, recomendacao;
	private double salario, tempCont;
	//contrutor vazio
	public Empregados() {
		
	}
	
	//contrutor carregado
	public Empregados(String nomeini, double salarioini, double tempContini, String recomendacaoini) {
		nome = nomeini;
		tempCont = tempContini;
		recomendacao = recomendacaoini;
		salario = salarioini;
		
	}
	
	//getters
	public String getNome() {
		return nome;
	}
	public double getTempCont() {
		return tempCont;
	}
	public String getRecomendacao() {
		return recomendacao;
	}
	public double getSalario() {
		return salario;
	}
	
	//setters
	public void setNome(String nomeNovo) {
		this.nome = nomeNovo;
	}
	public void setTempCont(float tempContNovo) {
		this.tempCont = tempContNovo;
	}
	public void setRecomendacao(String recomendacaoNovo) {
		this.recomendacao = recomendacaoNovo;
	}
	public void setSalario(float salarioNovo) {
		this.salario = salarioNovo;
	}
	
	//metodos de operação
	
	//reajuste de salario sem parametro
	public void reajusteSalario() {
		if(this.tempCont <= 2) {
			this.salario += 100;
		}
		else {
			this.salario += 150;
		}
	}
	
	//reajuste de salario com validação de recomendação
	public void reajusteSalario(String validaRecom) {
		if(!validaRecom.equalsIgnoreCase(recomendacao)) {
			if(this.tempCont <= 2) {
				this.salario += 100;
			}
			else {
				this.salario += 150;
			}
		}
		else 
			this.salario += 300;
		
	}
	
	public void reajusteSalario(String validaRecom, String letraini) {
		if(!validaRecom.equalsIgnoreCase(recomendacao)) {
			if(this.tempCont <= 2) {
				this.salario += 100;
			}
			else {
				this.salario += 150;
			}
		}
		else {
			this.salario += 300;
			if(letraini.toUpperCase().charAt(0) == recomendacao.toUpperCase().charAt(0)) {
				this.salario += 50;
			}
		}
	}
	
	//mostrar dados
	public void showInf() {
		System.out.println(this.nome);
		System.out.println(this.salario);
		System.out.println(this.tempCont);
		System.out.println(this.recomendacao + "\n");
	}

}
