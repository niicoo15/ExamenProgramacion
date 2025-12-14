package introduccion;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class ejercicio_5_examen_Nicolae_Poenaru {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println();
		for ( int i = 0; i<=7; i++) {
			System.out.print(i + " ");
		}
		
		System.out.println();
		System.out.print("---------------");
		System.out.println();
		//Creo las variables que necesito
		int fila = 8;
		int col = 8;
		int fCab = 0;
		int cCab = 1;
		int fPeon = 6;
		int cPeon = 1;
		int contadorPosib = 0;
		//Impresion del tablero con las piezas
		char [][] tablero = new char[fila][col];
		for ( int i = 0; i<tablero.length; i++) {
			for ( int j = 0; j<tablero[i].length; j++) {
				tablero[i][j]='.';
				tablero[fCab][cCab] = 'C';
				tablero[fPeon][cPeon] = 'P';
				
				System.out.print(tablero[i][j] + " ");
		}
			System.out.println();
	}
		System.out.println();
		
		int contador = 0;
		//Creo el switch para elegir que piezas mover
		while(contador ==0) {
			System.out.println("1. Caballo");
			System.out.println("2. Peon");
			System.out.println("3. Salir");
			System.out.println();
			System.out.println("¿Que quieres hacer?: ");
			int movimiento = sc.nextInt();
			//Movimiento del caballo
		switch(movimiento) {
		case 1:
			for ( int i = 0; i<tablero.length; i++) {
				for ( int j = 0; j<tablero[i].length; j++) {
					tablero[i][j]='.';
					tablero[fCab][cCab] = 'C';
					tablero[fPeon][cPeon] = 'P';
					
					System.out.print(tablero[i][j] + " ");
			}
				System.out.println();
		}
			int[] posbF = new int[8];
            int[] posbC = new int[8];
            int contadorValidos = 0;
            
            int[] movF = {-2, -2, -1, -1,  1, 1,  2, 2};
            int[] movC  = {-1,  1, -2,  2, -2, 2, -1, 1};		
            
            for (int i = 0; i < 8; i++) {
                int nuevaF = fCab + movF[i];
                int nuevaC = cCab + movC[i];

                if (nuevaF >= 0 && nuevaF < 8 && nuevaC >= 0 && nuevaC < 8 && tablero[nuevaF][nuevaC] == '.') {                   
                    posbF[contadorValidos] = nuevaF;
                    posbC[contadorValidos] = nuevaC;
                    System.out.println((contadorValidos + 1) + ". Mover a (" + nuevaF + " , " + nuevaC + ")");
                    contadorValidos++;
                }
            }

            System.out.print("Elige el índice del movimiento: ");
            int opcion = sc.nextInt();
            
            tablero[fCab][cCab] = '.';
            fCab = posbF[opcion - 1];
            cCab = posbC[opcion - 1];
            tablero[fCab][cCab] = 'C';
            System.out.println();
            for ( int i = 0; i<tablero.length; i++) {
				for ( int j = 0; j<tablero[i].length; j++) {
					System.out.print(tablero[i][j] + " ");
				}
				System.out.println();
            }
            break;
        
			//Movimiento del peon
		case 2:
				System.out.println("Movimientos validos del peon: ");
				System.out.println("[" +  contadorPosib + "] " + "(" + (fPeon-1) + "," + cPeon + ")");
				if (tablero[fPeon-1][cPeon] == '.' && fPeon >=0) {
				
				tablero[fPeon][cPeon] = '.';
				tablero[fPeon-1][cPeon] = 'P';
				
				
				} else {
					System.out.println("No se puede mover ahi el peon.");
					for ( int i = 0; i<tablero.length; i++) {
						for ( int j = 0; j<tablero[i].length; j++) {
							System.out.print(tablero[i][j] + " ");
						}
						System.out.println();
					}
					break;
				}
				for ( int i = 0; i<tablero.length; i++) {
					for ( int j = 0; j<tablero[i].length; j++) {
						System.out.print(tablero[i][j] + " ");
					}
					System.out.println();
				}
				fPeon = fPeon-1;
				
				break;
			// Salida del programa
		case 3:
			System.out.println("Fin del programa");
			contador++;
			break;		
		}
}
}
}