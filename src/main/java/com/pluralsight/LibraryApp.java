package com.pluralsight;

import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {

        ///  adding a scanner ////
        Scanner scanner = new Scanner(System.in);

        // calling instance//
        //  Book Books = new Book();

        Book[] booklibrary = {
                new Book(1, "3435454", " The Odyssey ", false, " "),
                new Book(2, "9780141", "Pride and Prejudice", true, " anthony "),
                new Book(3, "9780439", "Harry Potter and the Goblet of Fire", false, ""),
                new Book(4, "9780069", "To Kill a Mockingbird", true, "Bob"),
                new Book(5, "9780743", "The Great Gatsby", false, ""),
                new Book(6, "95860316", "The Catcher in the Rye", false, ""),
                new Book(7, "97801404", "The Iliad", true, "Charlie"),
                new Book(8, "97802611", "The Fellowship of the Ring", false, ""),
                new Book(9, "97802611", "The Two Towers", false, ""),
                new Book(10, "9780261", "The Return of the King", true, "Diana"),
                new Book(11, "93801401", "Crime and Punishment", false, ""),
                new Book(12, "9780140", "The Aeneid", false, ""),
                new Book(13, "9780141", "1984", true, "Ethan"),
                new Book(14, "9780141", "Jane Eyre", false, ""),
                new Book(15, "97801414", "Wuthering Heights", true, "Fiona"),
                new Book(16, "978054792", "The Hobbit", false, ""),
                new Book(17, "978038547", "Zen and the Art of Motorcycle Maintenance", false, ""),
                new Book(18, "978030727", "The Road", true, "George"),
                new Book(19, "978045152", "Animal Farm", false, ""),
                new Book(20, "9780060", "Brave New World", false, "")

        };

        //Screens //


        System.out.println("====== WELCOME TO THE LIBRARY BOOK  ====== ");
        System.out.println();

        System.out.println("What Brings You In today? ");

        System.out.println("Show Available Books 1: ");

        System.out.println("Show Checked out Books 2: ");

        System.out.println("Exit 3:");

        System.out.println();

        System.out.print("Please Enter Your Command: ");
        int user = scanner.nextInt();

        /// is checkout false///

        switch (user){
            case 1:
                showavailablebooks(booklibrary);
                break;

            case 2:
                showcheckedoutbooks(booklibrary);
                break;




        }



        System.out.println("-------------- WHAT WOULD YOU LIKE TO SELECT? ---------------- ");
        System.out.println("==========  1 FOR A BOOK TO CHECKOUT /n  2 TO GO TO MAIN MANU /n 3 TO RETURN A BOOK BACK =========");
        int userselection = scanner.nextInt();

        if (userselection ==1){

            //scanner.nextLine();
            System.out.println("What is your Name ?");
            String name = scanner.nextLine();
            scanner.nextLine();
            System.out.println(name + " " +"Welcome to Our Checkout ! " );
            System.out.println("What Book Would You like to Check out today enter the ID number please ? ");
            int bookchekout = scanner.nextInt();


            for (Book book: booklibrary){
                if(book.getId() == bookchekout){
                    System.out.println(" Would You Like to Check out Your Book ?");
                    System.out.println("Book ID:" + book.getId());
                    System.out.println(("ISBN:" + book.getIsbn()));
                    System.out.println("Title :" + book.getTitle());
                    break;

                }


            }
        } else if (userselection == 2) {
            System.out.println(" You will Exit ");


        } else if (userselection == 3) {
            System.out.println("Please Press C to Check In a Book and X to Go back To main Manu");
            String userreturnselection = scanner.nextLine();
            scanner.nextLine();
            if (userreturnselection == "C"){
                System.out.println("Please Enter The UserID ? ");
                int useridreturn = scanner.nextInt();
                for(Book book : booklibrary){
                    if (book.getId() == useridreturn){
                        book.getCheckoutto();
                        break;
                    }
                }

            }


        }

         else {
            System.out.println("Invaild Entry !!!");
        }




    }

    public static void showavailablebooks(Book[] books){
        System.out.println(" --------------AVAILABLE BOOKS -----------------------");

        for(Book vbook : books){
            if(vbook.isIscheckout())

            System.out.println("ID:" + vbook.getId() + " "  + "ISBN:" + vbook.getIsbn() + " " + "Title: " + vbook.getTitle() + " ") ;


        }

    }
public static void showcheckedoutbooks (Book[]books){
    System.out.println("------------------------ CHECKED OUT BOOK --------------------------");
    for(Book cbook : books){
        if (! cbook.getCheckoutto().equals("")){
            System.out.println("ID: " + cbook.getId() + " " +  "Title: " + cbook.getTitle() + " " + "Checked out By: " + cbook.getCheckoutto());
            System.out.println();
        }
    }
}


}





