package Introducao;
public class ArrayMultidimensionais2 {
    public static void main(String[] args) {
        int array[][] = new int[3][];

        array[0] = new int[2];
        array[1] = new int[4];
        array[2] = new int[8];

        for (int[] l: array){
            System.out.println("\n------");
            for (int c: l){
                System.out.print(c + "  ");
            }
        }
    }
}
