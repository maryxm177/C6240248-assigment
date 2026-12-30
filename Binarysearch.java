package Assignment;

import java.util.Scanner;

public class Binarysearch {
    static void main() {
        Scanner input=new Scanner(System.in);
        int[] ports={21,22,25,53,80,110,143,443,3306};
        System.out.println("Enter port number: ");
        int search= input.nextInt();
        int low=0;
        int high= ports.length-1;
        int position=-1;
        while (low<=high){
            int mid=(low+high)/2;
            if (ports[mid]==search){
                position=mid;
                break;
            } else if (search>ports[mid]) {
                low=mid+1;
            }else {high=mid-1;}
        }
        if (position!=-1){
            System.out.println("port found");
            System.out.println("port number: " + search);
            System.out.println("position: " + (position+1));
        }else {
            System.out.println("port not found");
        }
        input.close();

    }
}
