import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;
import static java.lang.Math.*;
public  class Main {


    public static void  main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите координаты точки x и y:");
        System.out.print("x=");
        double x = in.nextDouble();
        System.out.print("y=");
        double y = in.nextDouble();
        String s = "";
        int i = 0;
        double pl = 0;
        String S;
        if (x == 0 && y == 0) {
            S = "в начале координат";
            System.out.println(S);
        } else if ((pow(x - 1, 2) + pow(y, 2) > 1) && (x > 0) && (pow(x, 2) + pow(y, 2) > 1) && (pow(x, 2) + pow(y - 1, 2) < 1)) {
            String $ = "В области M1";
            i = 1;
        } else if ((pow(x + 1, 2) + pow(y, 2) < 1) && (pow(x, 2) + pow(y - 1, 2) < 1)) {
            S = "В области M2";
            i = 2;
            System.out.println(S);
        }else if((y>0)&&(pow(x,2)+pow(y-1,2)>1)&&(pow(x-1,2)+pow(y,2)<1)) {
            S = "В области M3";
            i = 3;
            System.out.println(S);
        }else if ((y<0)&&(pow(x+1,2)+pow(y,2)>1&&(pow(x-1,2))+pow(y,2)>1)&&(pow(x,2)+pow(y,2)<1)) {
            S = "В области M4";
            i = 4;
            System.out.println(S);
        }else if ((pow(x,2)+pow(y+1,2)>1)&&(x>-2)&&(x<0)&&(y>-2)&&(y<-1)) {
            S = "В области M5";
            i = 5;
            System.out.println(S);
        }else {
            S = "вне всех обозначенных областей";
            System.out.println(S);
        }
        System.out.println("Положение точки:"+s);
        switch(i) {
            case 1:
                pl = pl / 4 + 1 - pl / 6 - sqrt(3) / 4;
                break;
            case 2:
                pl = (pl / 2 - 1);
                break;
            case 3:
                pl = 1 - pl / 4 + pl / 4;
                break;
            case 4:
                pl = (sqrt(3) / 4 - pl / 12) * 2;
                break;
            case 5:
                pl = 1 + 1 - pl / 4;
                break;
        }
        if(i!=0)
            System.out.printf("Площадь M% d:%.3f",i,pl);
        }
    }

