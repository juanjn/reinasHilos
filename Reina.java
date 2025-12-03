import java.util.Arrays;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Reina extends Thread{
	private LinkedList<Tablero> L= new LinkedList<Tablero>();
	private int soluciones = 0;

	public Reina(){

	} 
	public Reina(Tablero t){
		L.add(t);
	}
	public int getSoluciones() {
        return soluciones;
    }
	boolean esComida(int col, Tablero tablero){
		boolean comida= true;
		int i, j=0;
		int reng= tablero.getRenglon();
		i=reng-1;
		int[] tab= tablero.getTablero();

		while((i>=0)&&(tab[i] !=col)){
			i--;
		}

		if(i<0){
			i=reng-1;
			j=col-1;
			while((i>=0) && (j>=0) && (tab[i]!=j)){
				i--;
				j--;
			}
			if((i<0)||(j<0)){
				i=reng-1;
				j=col+1;
				while((i>=0)&&(j<Tablero.TAM)&&(tab[i]!=j)){
					i--;
					j++;
				}
				if((i<0)||(j>=Tablero.TAM)){
					comida=false;
				}
			}
		}  
		return comida;
	}
	int calculaReinas(){
		int num_sol=0;
		Tablero elem;
		Tablero nuevo;
		int r;
		int[] tab;

		try{
			while((elem=L.removeLast())!=null){
				r=elem.getRenglon();
				tab=elem.getTablero();
				if(r<Tablero.TAM){
					for(int col=0; col<Tablero.TAM;col++){
						if(!esComida(col,elem)){
							tab[r]=col;
							nuevo= new Tablero(tab.clone(),r+1);
							tab[r]=-1;
							L.add(nuevo);
						}
					}
				}else{
					num_sol+=1;
				}
			}
		}catch (NoSuchElementException e){
			
		}
		return num_sol;
	}
	@Override
    public void run() {
        soluciones = calculaReinas();
    }

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Ingresa el tamaño del tablero:");
		int n= sc.nextInt();
		Tablero init= new Tablero(n);
		int soluciones;
		/*
		Reina reinas =new Reina(init);
		System.out.println("Tablero: "+Tablero.TAM+"\n");
		soluciones= reinas.calculaReinas();
		System.out.println("Soluciones: "+soluciones);
		*/
		// Crear N hilos, uno por cada columna inicial
        Reina[] hilos = new Reina[n];
        for (int col = 0; col < n; col++) {
            int[] tab = init.getTablero().clone();
            tab[0] = col;
            Tablero parcial = new Tablero(tab, 1);
            hilos[col] = new Reina(parcial);
            hilos[col].start(); 
        }

        // Esperar a que todos terminen
        int total = 0;
        for (Reina hilo : hilos) {
            try {
            	hilo.join(); 
            	total += hilo.getSoluciones();
            }catch (InterruptedException e) {
                System.out.println("Error");
            }	
        }

        System.out.println("Soluciones: " + total);
    }
	
}