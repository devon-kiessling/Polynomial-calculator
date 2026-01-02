/*
*/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class PolyCalc {

    Polynomial polys[] = new Polynomial[50];
    public ArrayList<Polynomial> history = new ArrayList<>();
    private int polyCount = 0; //number of polynomials in the memory

    public static void main(String[] args) {

        PolyCalc pc = new PolyCalc();
        pc.procLoop();
    }

    public Polynomial getPolyByName(String name){

        for (int i = 0; i < polyCount; i++) {

            if (polys[i].getName().equals(name)) {

                return polys[i];
            }

        }
        return null;
    }

    public void appendPoly(Polynomial poly) {

        if (polyCount >= 50) {

            throw new IllegalStateException("the maximum number of polynomials have been reached"); 
            // i had to look up basically all of the exceptions because I didnt know how to use them, and it seemed somewhat more simple.
        }

        polys[polyCount++] = poly;// stores poly in the polys array at the postion of polyCount, then incraments the position
    }
    public void procLoop() { //this is used to get all the user info and pass it the methods
        
        Scanner scanner = new Scanner(System.in);
        while (true) {

            try {

                System.out.println("What do you want to do? Enter a single character indicated below");
                System.out.println("{C}reate, {A}dd, {M}ultiply, {D}ifferenciate, {E}valuate, {Q}uit");
                
                String choice = scanner.nextLine().trim().toUpperCase();
                if (choice.isEmpty()) {

                    System.out.println("Invalid input. please enter a non-empty choice.");
                    continue;
                }
                switch (choice.charAt(0)) { // this is a saftey in case they enter multiple things, it should take the first letter
                    
                    case 'C':
                        //creat a polynomial and store it
                        System.out.println("Enter a name for the polynomial");
                        String name = scanner.nextLine();

                        System.out.println("Enter the degree for the polynomial");
                        int degree = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Enter the polynomial's coefficints as a list, separating each coefficent by a space, and if the coefficient is negative, put a - before it");
                        String coefs = scanner.nextLine();
                        Collections.reverse(Arrays.asList(coefs));
                        Polynomial poly = new Polynomial(name, degree, Coefficients.parseCoeffs(degree, coefs));
                        appendPoly(poly);
                        System.out.println("Polynomial created! : " + poly);
                        

                        break;
                    case 'A':

                        //add two polynomials;
                        System.out.println("Enter the name of the first polynomial to add");
                        String polyName1Add = scanner.nextLine();
                        Polynomial poly1Add = getPolyByName(polyName1Add);


                        System.out.println("Enter the name of the second polynomial to add");
                        String polyName2Add = scanner.nextLine();
                        Polynomial poly2Add = getPolyByName(polyName2Add);

                        if (poly1Add != null && poly2Add != null) {
                            Polynomial sum = poly1Add.add(poly2Add);
                            System.out.println(sum.toString());//toString is unnecessary, it is simply here for reference
                        }
                        else
                        {
                            System.out.println("One or both of the polynomials do not exist.");
                            break;
                        }
                        
                        break;
                    case 'M':
                        
                    //multiply two polynomials;
                        System.out.println("Enter the name of the first polynomial to multiply");
                        String polyName1Multiply = scanner.nextLine();
                        Polynomial poly1Multiply = getPolyByName(polyName1Multiply);


                        System.out.println("Enter the name of the second polynomial to multiply");
                        String polyName2Multiply = scanner.nextLine();
                        Polynomial poly2Multiply = getPolyByName(polyName2Multiply);

                        if (poly1Multiply != null && poly2Multiply != null) {

                            Polynomial product = poly1Multiply.multiply(poly2Multiply);
                            System.out.println(product.toString());//toString is again unnecessary, it is simply here for reference
                        }

                        
                        break;
                    case 'D':
                    
                    System.out.println("Enter the name of the polynomial to differentiate");
                    String polyNameDiff = scanner.nextLine();
                    Polynomial polyDiff = getPolyByName(polyNameDiff);
                
                    if (polyDiff != null) {
                        Polynomial derivative = polyDiff.differentiate();
                        appendPoly(derivative); // Store the result in memory
                        System.out.println("The derivative is: " + derivative);
                    } 
                    else {
                        System.out.println("Polynomial not found.");
                    }
                        
                        
                    break;

                    case 'E':
                        
                        //evaluate polynomial
                        System.out.println("Enter the name of the polynomial to evaluate");
                        String polyNameEvaluate = scanner.nextLine(); // get poly name and get value
                        Polynomial polyEvaluate = getPolyByName(polyNameEvaluate);

                        if (polyEvaluate!= null) { //if the entry is good, then choose a val to evaluate by

                            System.out.println("Enter the value for x");
                            int x = scanner.nextInt();
                            scanner.nextLine();
                            double evaluatedPoly = polyEvaluate.evaluate(x); // pass the x val to the method
                            System.out.println("The evaluated polynomial is: " + evaluatedPoly);
                        }

                        //evaluate();
                        break;
                    case 'H':
                    
                        System.out.println(history); // print out the full list of results, whether its creating a new poly, or the result of addtion multiplication evalutation, or differentiation
                        break;
                    case 'Q':
                    
                        scanner.close();
                        System.out.println("Goodbye!");
                        return;

                    default:

                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (Exception ex) {

                System.out.println("Error: " + ex);
                ex.printStackTrace(); // this allows us to see where any errors are and helps debug what line we shoudl look at
            }
            
        }
        
    }
}