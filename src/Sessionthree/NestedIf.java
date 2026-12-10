package Sessionthree;

public class NestedIf {
    static void main(String[] args) {

        String name = "Abdelrahman";
        int grade = 100;

/*        if ( name.equalsIgnoreCase("abdelrahman") && grade == 100 )
            System.out.println("Fail");


 */
        if (name.equalsIgnoreCase("Abdelrahman"))
            System.out.println("Condition 1 passed");

        {
            if (grade== 100)
            {
                System.out.println("Condition 2 passed");
            }


        }



    }


}

