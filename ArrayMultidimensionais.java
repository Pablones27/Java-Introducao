package Introducao;
public class ArrayMultidimensionais {
    public static void main(String[] args) {
        int[][] dias = new int[3][3];
        dias[0][0] = 30;
        dias[0][1] = 29;
        dias[0][2] = 31;
        dias[1][0] = 28;
        dias[1][1] = 25;
        dias[1][2] = 24;
        dias[2][0] = 33;
        dias[2][1] = 35;
        dias[2][2] = 41;
        
        for (int l = 0; l < dias.length; l++) {
            for (int c = 0; c < dias.length; c++) {
                System.out.println(dias[l][c]);
            }
        }

        System.out.println("-------------------------------");

        for (int[] l: dias){
            for (int c: l){
                System.out.println(c);
            }
        }
    }
}
