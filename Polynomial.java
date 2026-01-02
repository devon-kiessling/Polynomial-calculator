
import java.util.Arrays;
import java.util.Collections;


public class Polynomial {

    private String name;
    private int degree;
    private Integer[] coefficients;
    private PolyCalc polyCalc;

    
    public Polynomial (String name, int degree, Integer[] inputCoefficients) {

        if (degree > 10) {
            // you may want to check my argument statements, i think I understand but Im not fully sure
            throw new IllegalArgumentException("Degree cannot be greater than 10"); //throw exception if degree is less than 10
        }
        this.name = name; 
        this.degree = degree;
        this.coefficients = new Integer[inputCoefficients.length]; //creat an array to store the coefficients
        for (int i = 0; i < inputCoefficients.length; i++) {
            this.coefficients[i] = inputCoefficients[inputCoefficients.length - 1 - i]; //copy the coefficient to an instance variable
        }
    }    

    


    public Polynomial add (Polynomial poly) {

        int maxDegree = Math.max(this.degree, poly.degree);// math max gets the greater of two entries(gets bigger degree)
        //this.degree is the poly that the method is called, and poly is the one that is being passed as, "method called on".add("argument")
        Integer[] resultCoeffs = new Integer[maxDegree + 1];
        
        Arrays.fill(resultCoeffs, 0);
        for (int i = 0; i <= maxDegree; i++) {
            int thisCoeff = i <= this.degree ? this.coefficients[i] : 0; // get coefficient from the greater, or if its out of bounds return 0
            int otherCoeff = i <= poly.degree ? poly.coefficients[i] : 0; //get the other 
            resultCoeffs[i] = thisCoeff + otherCoeff;
        }
        Collections.reverse(Arrays.asList(resultCoeffs));
        return new Polynomial(this.name + "+" + poly.name, maxDegree, resultCoeffs); 
        // return new polynomial representing sum
    }


    public Polynomial multiply (Polynomial poly) {
        
        int resultDegree = this.degree + poly.degree;// the degree of the resulting polynomial is the sum of the degrees of both polynomials
        if (resultDegree > 10) {
            throw new IllegalArgumentException("Resulting polynomial degree would exceed 10");
        }

        Integer[] resultCoeffs = new Integer[resultDegree + 1]; // creates an array to store the coefficients of the result polynomial
        
        for (int i = 0; i <= this.degree; i++) { // Loop through each coefficient of the first polynomial
            for (int f = 0; f <= poly.degree; f++) {
                if (resultCoeffs[i + f] == null) { // check for the current coefficient in resultCoeffs is null
                    resultCoeffs[i + f] = 0; // If null, initialize it to 0
                }
                resultCoeffs[i + f] += this.coefficients[i] * poly.coefficients[f];
            }
        }
    
        return new Polynomial(this.name + "*" + poly.name, resultDegree, resultCoeffs);
    }

    
    public Polynomial differentiate() {
        int[] derivedCoeffs = new int[coefficients.length - 1];
        if (degree == 0) {
            return new Polynomial(name + "'", 0, new Integer[]{0});
        }
        

        Integer[] newCoefficients = new Integer[degree];
    
        for (int i = 1; i <= degree; i++) {
            newCoefficients[i-1] = coefficients[i] * i;
        }
        Collections.reverse(Arrays.asList(newCoefficients));
        return new Polynomial(name + "'", degree - 1, newCoefficients);
        
    }


    public double evaluate(int x){

        double result = 0.0;
        for (int i = 0; i <= degree; i++) {

            result += coefficients[i] * Math.pow(x, i);
        }    

        return result;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append(name);
        sb.append(" = ");

        boolean firstTerm = true;
        for (int i = degree; i >= 0 ; i--) {

            if (coefficients[i]!= 0) {
                if(!firstTerm){
                    sb.append(" + ");
                }
                sb.append(coefficients[i]);
                if((i) > 0){
                    sb.append("x^").append(i);
                }
                firstTerm = false;
            }
        }
        if(firstTerm){
            sb.append("0");
        }
        return sb.toString();
    }
}
