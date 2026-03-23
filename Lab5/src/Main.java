import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static int n;
    private static int m;
    private static int p;
    //static int[] a,b,c;
    private static List<Integer> a;
    private static List<Integer> b;
    private static List<Integer> c = new ArrayList<>();
    static int[] d;


    public static void main(String[] args) throws IOException {
        //System.out.println("Hello world!");
        Scanner scanner = new Scanner(new BufferedReader(new FileReader("input.txt")));
        citireFisier(scanner);
        interclaseaza(a, n, b, m, c);
        scrieFisier();

        Scanner scanner1=new Scanner(new BufferedReader(new FileReader("input2.txt")));
        citireFisier2(scanner1);
        QSort(d,0,p-1);
        //System.out.println(Arrays.toString(d));
        scrieFisier2();
    }

    public static void citireFisier(Scanner scanner) throws IOException {
        //n=scanner.nextInt;
        //int[] a=new int[n];
        //for(int i=0;i<n;i++)
        //a[i]=scanner.nextInt;
        n = Integer.parseInt(scanner.nextLine());
        String linie1 = scanner.nextLine();
        String[] parts1 = linie1.split(" ");
        a = new ArrayList<>(n);
        for (String part : parts1) {
            a.add(Integer.parseInt(part));
        }
        m = Integer.parseInt(scanner.nextLine());
        String linie2 = scanner.nextLine();
        String[] parts2 = linie2.split(" ");
        b = new ArrayList<>(m);
        for (String part : parts2) {
            b.add(Integer.parseInt(part));
        }


//        System.out.println(a);
//        System.out.println(b);
    }

    public static void citireFisier2(Scanner scanner) throws IOException {
        p= scanner.nextInt();
        d=new int[p];
        for(int i=0;i<p;i++)
            d[i]=scanner.nextInt();

//        System.out.println(Arrays.toString(d));
    }

    public static void interclaseaza(List<Integer> a, int n, List<Integer> b, int m, List<Integer> c) {
        int k = 0;
        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            if (a.get(i) == b.get(j)) {
                c.add(a.get(i));
                i++;
                k++;
            } else if (a.get(i) < b.get(j)) {
                c.add(a.get(i));
                i++;
                k++;
            } else {
                c.add(b.get(j));
                j++;
                k++;
            }
        }

        while (i < n) {
            c.add(a.get(i));
            i++;
            k++;
        }

        while (j < m) {
            c.add(b.get(j));
            j++;
            k++;
        }

//        System.out.println(c);


    }


    public static void QSort(int[] d,int p,int q){
        int i=p;
        int j=q;
        int x=d[(p+q)/2];
        do{
            while(d[i]<x)
                i++;
            while(d[j]>x)
                j--;
            if(i<=j){
                int z=d[j];
                d[j]=d[i];
                d[i]=z;
                i++;
                j--;
            }
        }while(i<=j);
        if(p<j)
            QSort(d,p,j);
        if(i<q)
            QSort(d,i,q);


    }

    public static void scrieFisier() throws IOException {
        FileWriter fileWriter=new FileWriter("output.txt");
        fileWriter.write(c.toString());
        fileWriter.close();
    }

    public static void scrieFisier2() throws IOException {
        FileWriter fileWriter=new FileWriter("output2.txt");
        fileWriter.write(Arrays.toString(d));
        fileWriter.close();
    }


}