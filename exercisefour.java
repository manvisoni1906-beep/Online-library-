import java.util.Scanner;
class library {

    String user_name ;
String book_name;
String course;
//  creating Array..
String[] books = new String[100];
int no_of_books = 0;
String newbook;
int count =0;
double roll_no;
Scanner sc = new Scanner(System.in);

    library(){
        System.out.println("Welcome To Maharishi Markandeshwar (Deemed To Be University ) Library!");
        books[0] = "Java";
    books[1] = "Python";
    books[2] = "Data Communication";
    books[3] = "C++";
    books[4] = "C";
    books[5] = "Web Designing";
    books[6] = "English Communication";
    books[7] = "Hindi";

    no_of_books = 8;
    }

void showavailablebooks(){
    System.out.println("The available books are : ");
    for(int i =0;i<no_of_books;i++){
        System.out.println(books[i]);
        }
    

}

    void issuebook(){
         
        System.out.println("Please Enter Your Name!");
         user_name = sc.nextLine();
        System.out.println("Please Enter Your Course!");
         course = sc.nextLine();
         System.out.println("Please Enter Your Roll No: ");
roll_no = sc.nextDouble();
sc.nextLine();

        System.out.println("Enter the book name you want to issue!");
 book_name =sc.nextLine();

for(int i =0;i<no_of_books;i++){
    //  Jo bhi book ka naam hai or agr wo string array ke andr present h to:
if(book_name.equalsIgnoreCase(books[i])){
System.out.println("The Book " + book_name +" has been issued to " + user_name);
return;
}
}

    System.out.println("Sorry " + user_name+"!The Book Is Not Available");

}

void addbook() {
        System.out.println("Enter book name:");
        String newbook = sc.nextLine();

        books[no_of_books] = newbook;
        no_of_books++;

        System.out.println(newbook + " Has been added!");
    }

    void returnbook(){
    System.out.println("Plese Enter Your Name: ");
    user_name = sc.nextLine();

    System.out.println("Plese Enter Your Course: ");
course = sc.nextLine();

System.out.println("Please Enter Your Roll No: ");
roll_no = sc.nextDouble();
sc.nextLine();

    System.out.println("Enter the book you want to return: ");
book_name = sc.nextLine();

for(int i =0;i<no_of_books;i++){
    if(book_name.equalsIgnoreCase(books[i])){
        System.out.println("Book already exists in library!");
        return;
    }
}

books[no_of_books] = book_name;
no_of_books++;

System.out.println("Thank You! " + user_name + 
"For Returning the " + book_name + " Book To The Library!");
System.out.println("The Record has been saved!");
}
}
class exercisefour{
    public static void main (String[] args ){
// You have to implement a library using java class library 
// Methods : issuebook , returnbook , show availablebooks , addbook
//  Properties : Array to store the available books ,
//  array to store the issued book 

Scanner pd = new Scanner(System.in);
library lib = new library();
while (true){
System.out.println("\n1. Show Books");
System.out.println("2. Issue Book");
System.out.println("3. Return Book");
System.out.println("4. Add Book");
System.out.println("5. Exit");
 System.out.println("Please Enter the choice!");

int choice = pd.nextInt();
pd.nextLine();

if(choice==1){
    lib.showavailablebooks();
}

else if(choice==2){
    lib.issuebook();
}

else if(choice==3){
    lib.returnbook();
}

else if(choice==4){
    lib.addbook();
}

else if(choice==5){
    System.out.println("Recorded Your Data!");
    break;
}
    }
}
}