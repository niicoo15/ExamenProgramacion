package introduccion;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class ejercicio_4_examen_Nicolae_Poenaru {
	public static void main(String[] args) {
		List<Integer> historial = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int dineroFisico= 0;
		int dineroBanco = 0;
		int ingreso = 0;
		int retirada = 0;
		int contador = 0;
		System.out.println("1. Consultar dinero");
		System.out.println("2. Ingresar dinero");
		System.out.println("3  Retirar dinero");
		System.out.println("4  Ver historial");
		System.out.println("5. Salir");		
		while (contador==0){
			System.out.println("Elige que quieres hacer: ");
			int opcion = sc.nextInt();
		switch(opcion) {
		case 1: 
			System.out.println("Saldo actual: " + dineroBanco);	
			break;
		case 2:
			do {
				System.out.println("Cuanto dinero quieres ingresar: ");
				ingreso = sc.nextInt();
			} while (ingreso<=0);
				dineroBanco = dineroBanco + ingreso;
				historial.add(ingreso);
				System.out.println("Nuevo saldo: " + dineroBanco + " euros" );
				break;
		case 3:
			do {
				System.out.println("Cuanto dinero quieres retirar: ");
				retirada = sc.nextInt();
				} while (retirada>dineroBanco || retirada<=0);
					System.out.println("Retirada realizada" );
					dineroFisico = dineroFisico + retirada;
					historial.add(-retirada);
					dineroBanco = dineroBanco - retirada;
					System.out.println("Nuevo saldo: " + dineroBanco + " euros" );
					break;
		case 4:
			System.out.println("--- HISTORIAL ---");
				for ( int i =0; i<historial.size(); i++) {
					if (historial.get(i)<0) {
						System.out.println("Retirada de " + (historial.get(i))*(-1));
					} else {
						System.out.println("Ingreso de " + historial.get(i));
					}
				}					
			break;
		case 5:
			System.out.println("Has cerrado la sesion" );
			contador++;			
			}	
		}
	}
}
