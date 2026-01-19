/*import java.util.Scanner;
public class w1 {

    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
    }
}*/

/* 
import java.util.Scanner;
public class w2pattern {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

/*

import java.util.Scanner;
public class w1 {

    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.err.println(" ");
        }
    }
} */
/* 
    import java.util.Scanner;
public class w1 {

    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.err.println(" ");
        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int printnum;
        int i;
        int j;
        for(i=1;i<=n;i++){
            if(i%2==0){
                printnum=0;
            }else{
                printnum=1;
            }for(j=1;j<=i;j++){
                System.out.print(printnum);
                if(printnum==1){
                    printnum=0;

                }else{
                    printnum=1;
                }
            }
            System.out.println();
        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=n;i>=0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }System.out.println("  ");
        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }System.out.println();
        }for(int k=n-1;k>0;k--){
            for(int l=1;l<=k;l++){
                System.out.print("*");

            }System.out.println();
        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int space=0;space<=n-i;space++){
                System.out.print(" ");
            }
            for(int star=1;star<=i;star++){
                System.out.print("*");


            }System.out.println("");
        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        
    }
}*//*import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }System.out.println();
        
        }for (int l=(n-1);l>=1;l--){
            for(int space=1;space<=n-l;space++){
                System.out.print(" ");
            }for(int star=1;star<=2*l-1;star++){
                System.out.print("*");

            }   System.out.println();     }
    }
}*/
/* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }for(int k=1;k<=i;k++){
                    System.out.print("*");
                }System.out.println();}
            for(int row=n-1;row>=1;row--){
                for(int space=1;space<=n-row;space++){
                    System.out.print(" ");
                }  for(int star=1; star<=row;star++){
                    System.out.print("*");
                } 
                  System.out.println();      
            }
        }
    } *//* 
   import java.util.Scanner;
   public class w2pattern {
   
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
         int n=scan.nextInt();
         for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }for(int k=1;k<=i*2-1;k++){
                System.out.print("*");
            }System.out.println();
         }for(int l=n-1;l>=1;l--){
            for(int space=1; space<=n-l;space++){
                System.out.print(" ");
            }for(int star=1;star<=l*2-1;star++){
                System.out.print("*");
            }System.out.println();
         }
    }
   }
 *//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++){
           for(int space=1;space<i;space++){
            System.out.print(" ");}
            for(int star=1;star<=(2*(n-i)+1);star++){
                System.out.print("*");
            }System.out.println();
        }
            for(int l=1;l<=n;l++){
                for(int j=1;j<=n-l;j++){
                    System.out.print(" ");

                }for(int k=1;k<=l*2-1;k++){
                    System.out.print("*");

                }System.out.println();
            
           

        }
    }
}*//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
     for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");

        }for(int k=1;k<=(i*2)-1;k++){
            if(k==1||k==(i*2)-1||i==n){
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }System.out.println();
     }for (int l=n-1;l>=1;l--){
        for(int space=1;space<=n-l;space++){
            System.out.print(" ");}
        for(int star=1;star<=(l*2)-1;star++){
        if(star==1||star==(l*2)-1||l==n){
        System.out.print("*");
        }else{
            System.out.print(" ");}
        }System.out.println();
     }
}    } *//* 
import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        for(int i=1;i<=n;i++ ){
            for(int j=n;j>=1;j--){
                for(int k=1;k<=n-i+1;k++){
                    System.out.print(j);
                }
            }System.out.println();
        }
    }
}*/import java.util.Scanner;
public class w2pattern {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int count=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
                count++;
            }System.out.println();
        }
    }
}
