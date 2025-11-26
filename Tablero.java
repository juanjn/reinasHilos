import java.util.Arrays;

public class Tablero{
	
	static int TAM =8;
	private int[] tablero;
	private int renglon;

	public Tablero(int n){
		TAM=n;
		tablero=new int[TAM];
		renglon=0;
		for(int i=0; i<TAM; i++)
			tablero[i]=-1;	
	}

	public Tablero(){
		this(TAM);
	}

	public Tablero(int[] tablero, int renglon){
		TAM= tablero.length;
		this.tablero=tablero;
		this.renglon=renglon;	
	}
	int[] getTablero(){
		return tablero;
	}
	int getRenglon(){
		return renglon;
	}

}