package controller;
import br.com.fatec.ed.pilhasInt.Pilha;
public class ConverteController {
	public ConverteController() {
		super();
	}
	
	public String decToBin(int num) throws Exception {
		Pilha pilha = new Pilha();
		String bin = "";
		if(num == 0) {
			return "0";
		}
		while(num!=0) {
        	pilha.push(num%2);
        	num /= 2;
        }
		try {
			while(pilha.size() != 0) {
				bin += Integer.toString(pilha.pop());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bin;
		
	}
}
