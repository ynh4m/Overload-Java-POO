package sobrecarga;

public class Main {

	public static void main(String[] args) {
		Empregados ana = new Empregados("Ana", 500.0, 2.5,"#");
		Empregados luan = new Empregados("Luan", 400.0, 1.0,"rui");
		Empregados laura = new Empregados("Laura", 300.0, 2.0,"Célia");
		
		ana.reajusteSalario();
		ana.showInf();
		
		luan.reajusteSalario("rui");
		luan.showInf();
		
		laura.reajusteSalario("célia", "c");
		laura.showInf();

	}

}
