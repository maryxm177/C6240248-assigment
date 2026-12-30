package Assignment;

import java.util.Scanner;

public class LinearSearch {
    public  static void main() {
        Scanner input=new Scanner(System.in);
        String[] ipAddresses={
                "192.168.1.10","192.168.1.15","192.168.1.12",
                "192.168.1.25","192.168.1.20"
        };
        System.out.println("Enter ip address: ");
        String search= input.nextLine();
        int position=-1;
        for (int i=0;i< ipAddresses.length;i++){
            if (ipAddresses[i].equals(search)){
                position=i;
                break;
            }
        }
        if (position!=-1){
            System.out.println("Device found!");
            System.out.println("ip address: " + search);
            System.out.println("position: " + (position+1));
        }else {System.out.println("Device not found in the network");}
        input.close();

    }
}
