package com.pluralsight;

public class Book {

    private int id;
    private String isbn;
    private String title;
    private boolean ischeckout;
    private String checkoutto;



    // these ara paramtertes where we accept the data ///


    Book(int id, String isbn, String title ,boolean ischeckout ,String checkoutto){
    this.id = id;
    this.isbn = isbn;
    this.title = title;
    this.ischeckout = ischeckout;
    this.checkoutto = checkoutto;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isIscheckout() {
        return ischeckout;
    }

    public void setIscheckout(boolean ischeckout) {
        this.ischeckout = ischeckout;
    }

    public String getCheckoutto() {
        return checkoutto;
    }

    public void setCheckoutto(String checkoutto) {
        this.checkoutto = checkoutto;
    }

    // method to check out the book ///

 // public void checkout(String name) {
    ///  if (ischeckout) {
     //     ischeckout = true;
      //    checkoutto = name;
      //    System.out.println(title + " Is now Checked out by " + name);
    //  } else {
     //     System.out.println(true + "Is already check out ");

    //  }
//
  //}
 // public void checkin(){
   // if (ischeckout){
 //       ischeckout = false;
      //  System.out.println(title + " is returned " + checkoutto );
   // }else {
    //    System.out.println(" its  already Available ! ");


    }

 ////   }
//}



