import java.util.Scanner;
public class Peliculas{
public static void main(String args[]){
Scanner cin = new Scanner(System.in);


 int numvot = 0;
 int op = 0;
 int sel = 0;
 int punteo = 0;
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


 System.out.println("¿cuantos votantes van a haber");
  numvot = cin.nextInt();
  int Votantes[][] = new int[numvot][10];

 do{
  System.out.println("1. Ingresar votos");
  System.out.println("2. Ver promedio de cada pelicula");
  System.out.println("3. Ver el puntaje de todas las  peliculas");
  System.out.println("4. Pelicula mas votada");
  System.out.println("5. Pelicula menos votada");
  System.out.println("6. Reporte ");
  System.out.println("7. Salir");
  System.out.print("Que desea hacer?: ");
   op = cin.nextInt();

    switch(op){

    case 1:
     System.out.println("ingrese el codigo del  usuario: ");
     sel = cin.nextInt();
      

      for(int y = 0; y < pelicula.length ; y++){
       System.out.println((y + 1) + ". " + pelicula[y]);

      }//ffin del for 1

      for(int x = 0; x < pelicula.length ; x++){        
        System.out.print("Ingrese la calificacion de " + pelicula[x] + ": ");
        punteo = cin.nextInt();
      
        if(punteo < 0 || punteo > 5){
         System.out.println("Solo  se permiten calificaciones del 0 al 5, voto nulo");
        }else{
         Votantes[sel - 1][x] = punteo;
      
        }
      }//fin del for 2

    

       System.out.println("finalizado");
       
    break; //fin del case 1 del menu







    case 2:
     for(int x = 0; x < pelicula.length; x++){
      for(int y = 0; y < pelicula.length; y++){

     System.out.println(x + ". " +  pelicula[x] + "    promedio: " + (Votantes[sel - 1][y] / pelicula.length));
      }
     }

    break;//fin del case 2 



    }//fin delswitch



  }while(op != 7);//fin del bucle completo
 }//fin de void main 
}//fin de public class