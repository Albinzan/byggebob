package project.byggebob; 
import java.util.Random;
import java.util.Scanner;
public class ProjectByggebob {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random r = new Random();
        int[] positioner = new int[2];
        int[] handelseplatser = new int[10];
        for (int i=0; i<=9; i++) {
            handelseplatser[i] = r.nextInt(44)+7;
        }
        for (int i=0; i<10; i++) {
            for (int j=i+1; j<10; j++) {
                while (handelseplatser[i] == handelseplatser[j]) {
                    handelseplatser[j] = r.nextInt(44)+7;
                }
            }
        }
        for (int i=0; i<10; i++) {
            System.out.println(handelseplatser[i]);
        }
        boolean run = true;
        
        System.out.println("Din plats är: " + (positioner[0]+1));
        System.out.println("Motståndare plats är: " + (positioner[1]+1));
        ritabanan(handelseplatser,positioner);
        //får koden att upprepas
        while (run) {            
            if (positioner[1]>=50) {
                run=false;
                System.out.println("Motståndaren vann!");
            }
            System.out.println("Din tur");
            input.nextLine();
            positioner[0]+=tärning();
            for (int i=0; i<10; i++) {
                if (positioner[0]>=50) {
                    run=false;
                    System.out.println("Du vann!");
                    break;
                }
                if (positioner[0]==handelseplatser[i]) {
                    positioner[0] = special(r.nextInt(2)+1, positioner[0]);
                    System.out.println("Din plats är nu: " + (positioner[0]+1));
                    break;
                }
                else if (i==9) {
                    System.out.println("Din plats är: " + (positioner[0]+1));
                }
                if (positioner[0]==positioner[1]) {
                    System.out.println("Ni hamnade på samma plats,");
                    if (r.nextInt(2)==0) {
                        positioner[0]-=2;
                        System.out.println("De knuffade back dig, ta två steg bakåt");
                    }
                    else {
                        System.out.println("Du knuffade förbi dem, gå ett steg framåt");
                        positioner[0]+=1;
                    }
                }                
            }
            System.out.println("Motståndare tur");
            input.nextLine();
            positioner[1]+=tärning();
            for (int i=0; i<10; i++) {
                if (positioner[1]>=50) {
                    run=false;
                    System.out.println("Motståndaren vann!");
                    break;
                }
                //kollar om spelaren är på en specialplats
                if (positioner[1]==handelseplatser[i]) {
                    positioner[1] = fiendespecial(r.nextInt(3)+1, positioner[1]);
                    System.out.println("Motsåndare plats är nu: " + positioner[1]);
                    break;
                }
                else if (i==9) {
                    System.out.println("Motståndare plats är: " + positioner[1]);
                }
            }
            if (positioner[0]==positioner[1]) {
                System.out.println("Ni hamnade på samma plats,");
                if (r.nextInt(2)==0) {
                    positioner[1]-=2;
                    System.out.println("Du knuffade back dem, ta två steg bakåt");
                }
                else {
                    System.out.println("De knuffade förbi dig, gå ett steg framåt");
                    positioner[1]+=1;
                }
            }
        }        
    }
    //tärningens funktion
    public static int tärning() {
        Random r = new Random();
        int slag = r.nextInt(6)+1;
        System.out.println("Tärningen slog: "+slag);
        return slag;
    }
    //spelarens special händelser
    public static int special(int a, int b) {
        System.out.println(a);
        switch (a) {
            case 1 -> { 
                System.out.println("Du föll i en grop, ta tre steg tillbaka.");
                b-=3;
            }
            case 2 -> {
                System.out.println("Du hittade en godis! Ta två steg frammåt.");
                b+=2;
            }
            case 3 -> {
                System.out.println("Ni måste spela en runda tärningtime!");
                if (tärningtime() == true) {
                    b+=6;
                }
                else {
                    b-=3;
                }
            } 
            }
        return b;
    }
    //special händelser för fienden
    public static int fiendespecial(int a, int b) {
        System.out.println(a);
        switch (a) {
            case 1 -> { 
                System.out.println("De föll i en grop, ta tre steg tillbaka.");
                b-=3;
            }
            case 2 -> {
                System.out.println("De hittade en godis! Ta två steg frammåt.");
                b+=2;
            }
            case 3 -> {
                System.out.println("Ni måste spela en runda tärningtime!");
                if (tärningtime() == true) {
                    b+=6;
                }
                else {
                    b-=3;
                }
            } 
        }
        return b;
    }
    public static boolean tärningtime() {
        Random r = new Random();
        boolean spelarevann = false;
        int num1 = r.nextInt(6)+1;
        int num2 = r.nextInt(6)+1;
        int total = num1+num2;
        System.out.println("Du fick: "+total);
        num1=r.nextInt(6)+1;
        num2=r.nextInt(6)+1;
        int total2 = num1+num2;
        System.out.println("Motstående spelare fick: "+total2);
        if (total>total2) {
            System.out.println("Du vann!");
            spelarevann = true;
        }
        else if (total<total2) {
            System.out.println("Motståndare vann!");
        }
        else {
            System.out.println("Ni fick samma, spela igen.");
            tärningtime();
        }
        return spelarevann;
    }
    public static void ritabanan(int[] a, int[] b) {
        int x=0;
        System.out.println();
        for (int i=0; i<50; i++) {
            x++;
            for (int j=0; j<a.length; j++) {
                if (i==a[j]) {
                    System.out.print("- ");
                    break;
                }
                else if (b[0]==i) {
                    System.out.print("1 ");
                    break;
                }
                else if (b[1]==i) {
                    System.out.print("2 ");
                    break;
                }
                else if (j==9) {
                    System.out.print("_ ");
                    break;
                }
                
            }
            if (x==10) {
                System.out.println();
                x=0;
            }
        }
    }
}