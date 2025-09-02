import java.util.Scanner;
public class Punteo{
public static void main(String args[]){
Scanner cin = new Scanner(System.in);
  
  int carnet = 0;
  int cantidad = 0;
  int puntuacion = 0;
  String pelicula[] = new String[10];
 pelicula[0] = "Busqueda implacable";
 pelicula[1] = "Wanted";
 pelicula[2] = "bad boys";
 pelicula[3] = "Sonic 3";
 pelicula[4] = "Interestelar";
 pelicula[5] = "Superman";
 pelicula[6] = "Fnaf";
 pelicula[7] = "Toy Story 5";
 pelicula[8] = "Shrek 5";
 pelicula[9] = "Elio";


  

 System.out.println("Identifiquese con su carnet");
  carnet = cin.nextInt();

 System.out.println("Cuantas personas calificaran las peliculas");
  cantidad = cin.nextInt();  

 int datos[][] = new int [10][cantidad];

 for(int i = 0; i < cantidad; i++){
 System.out.println("persona #" + (i + 1));

    for(int j = 0; j < 10; j++){
         
      System.out.println("Ingrese la puntuacion para la pelicula: " + pelicula[j]);
       puntuacion =  cin.nextInt();

       datos[j][i] = puntuacion;

    }
  }

 }//fin de void main 
}//fin de public class