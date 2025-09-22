import java.util.Scanner;

public class bill {
    public static void main(String args[]){
        float pencil , pen , eraser ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Price of each of the items below : ");
        pencil = sc.nextFloat();
        pen = sc.nextFloat();
        eraser = sc.nextFloat();
        System.out.print("The total bill is : ");
        System.out.print(pen+pencil+eraser);
        System.out.print("\nThe total bill after 18% GST is : ");
        System.out.print((pencil+pen+eraser)+0.18f*(pencil+pen+eraser));
    }
}
