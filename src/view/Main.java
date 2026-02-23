package view;

import controller.TopicController;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        TopicController topicController=new TopicController();
        while(true){
            System.out.println("====Logger Program=====");
            System.out.println("1. Add Topic");
            System.out.println("2. View Topic");
            System.out.println("3. Exit");

            System.out.println("Please enter your choice");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Enter topic name: ");
                    String name=sc.nextLine();
                    String tresult=topicController.addTopic(name);
                    System.out.println(tresult);
                    break;
                case 2:
                    System.out.println("Here are the topics");
                    break;
                case 3:
                    System.out.println("Exiting....");
                    sc.close();
                    return;
                default:
                    System.out.println("Enter a valid choice");



            }
        }
    }
}