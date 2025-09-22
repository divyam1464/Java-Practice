import java.util.* ;
public class squareArea {
    public static void main(String args[]){
        int side ;
        System.out.print("Enter the side of the square: ");
        Scanner sc = new Scanner(System.in);
        side = sc.nextInt();
        System.out.print(side*side);
    }
}
