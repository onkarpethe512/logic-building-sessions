class LN {

    public static void main(String[] args) {

        int n1 = 5, n2 = 6, n3 = 7;

        //one can change values of n1,n2 and n3

        if( n1 > n2 && n1 > n3)
            System.out.println("the largest number is:" + n1);

        else if (n2 > n1 && n2 > n3)
            System.out.println("the largest number is:" + n2);

        else
            System.out.println("the largest number is:" + n3);
    }
}