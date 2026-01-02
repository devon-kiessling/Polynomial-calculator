public class Coefficients {
    public static Integer[] parseCoeffs(int degree, String coefs) {


        String[] parts = coefs.trim().split("\\s+"); // Im not sure if we need trim, but when looking at the documentation for stings it made sense for completion

        if (parts.length != degree + 1) {
            throw new IllegalArgumentException("Number of coefficients must match degree + 1"); // again I had to look up how to do exceptions
        }
        
        Integer[] coefficients = new Integer[degree + 1];

        try {

            for (int i = 0; i <= degree; i++) {

                coefficients[i] = Integer.valueOf(parts[i]); //value of instead of parseInt because parse returns int, while value of returns type Integer(nonPrimitive)
            }

        } catch (NumberFormatException exept) {

            throw new IllegalArgumentException("Invalid coefficient format");
        }

        return coefficients;
    }     



}   
