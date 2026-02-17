import  java.io.*;
import java.util.Scanner;

public class FileIoOperation {

    Scanner sc = new Scanner(System.in);
    public String fileName;

    public void createFile(){
        sc.nextLine();
        System.out.print("Enter The Name of File :- ");
        fileName = sc.nextLine().trim();

        if(fileName.isEmpty()){
            System.out.println("File Name can't be empty...");
            return;
        }

        if(!fileName.endsWith(".txt")){
            fileName = fileName + ".txt";
        }
        File f = new File(fileName);

        try {
            if(f.createNewFile()){
           System.out.println("File Created Successfully....!");
        }else{
           System.out.println("This File already exsist....!");
        }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }

    public void writeFile(){

        sc.nextLine();

        System.out.print("Enter The File Name :- ");
        fileName = sc.nextLine();

            if(fileName == null || fileName.isEmpty()){
                System.out.println("Create Your file name :- ");
                return;
            }

            sc.nextLine();
            System.out.print("Enter Your Note Here :- ");
            String note = sc.nextLine();

            if(note.isEmpty()){
                System.out.println("Note is empty Not allowed.");
                return;
            }

            
            try {
                 FileWriter fw = new FileWriter(fileName,true);  

                 fw.write(note + System.lineSeparator());

                 fw.close();
                 System.out.println("Note Added Successfully....!");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            } 
   
    }

    public void readFile(){
        sc.nextLine();
        
        System.out.print("Enter The File Name :- ");
        fileName = sc.nextLine();
        
        if(fileName == null || fileName.isEmpty()){
            System.out.println("Create File name :--- ");
            return;
        }

        File f = new File(fileName);
        if(!f.exists()){
            System.out.println("Does't exsist...");
            return;
        }


        try {
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;

            while((line = br.readLine()) != null){
               System.out.println(line);
            }

            br.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        




    }
    public static void main(String[] args) throws Exception {
        FileIoOperation fp = new FileIoOperation();
        
        while (true) { 
            System.out.println("1. Create File");
            System.out.println("2. Writeting inside File");
            System.out.println("3. Read File");
            System.out.println("4. Exit");
            System.out.print("Enter The Choice here :- ");
            int choice = fp.sc.nextInt();

            switch(choice){

                case 1:{
                    fp.createFile();
                    break;
                }
                case 2:{
                    fp.writeFile();
                    break;
                }
                case 3:{
                    fp.readFile();
                    break;
                }
                case 4:{
                    System.out.println("Thank You For supporting us...");
                    return;
                }
                default:{
                    System.out.println("Enter Inavlied Input.");
                }
            }
        }
    }
}
