import java.util.Scanner;
public class Lab10 {
    public static void main(String[] args){
        Scanner Sc=new Scanner(System.in);
        int i,rem=0,accept,sent;
        int a[]=new int[20];
        System.out.println("Enter the no. of packets");
        int n=Sc.nextInt();
        System.out.println("Enter the bucket capacity");
        int bc=Sc.nextInt();
        System.out.println("Enter the output rate");
        int rate=Sc.nextInt();
        System.out.println("Enter the size of packets");
        for(i=1;i<=n;i++){
            a[i]=Sc.nextInt();
        }
        System.out.println("Clock \t packet size \t   accept \tsent \t remaining");
        for(i = 1; i <= n; i++) {
          
            if (rem + a[i] <= bc) {
                accept = a[i];
            } else {
                accept = bc - rem; 
            }

            rem += accept;

          
            if (rem >= rate) {
                sent = rate;
                rem -= rate;
            } else {
                sent = rem;
                rem = 0;
            }

            
            System.out.println(i + "\t\t" + a[i] + "\t\t" + accept + "\t" + sent + "\t" + rem);

        }
    Sc.close();
    }
}
