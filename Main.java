import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Sample Testcase JSON (hardcoded as Map instead of org.json)
        int n = 4;
        int k = 3;

        // store roots as (base, value)
        String[][] rootsInput = {
                {"10", "4"},
                {"2", "111"},
                {"10", "12"},
                {"4", "213"}
        };

        List<BigInteger> roots = new ArrayList<>();

        // Convert to decimal
        for (String[] root : rootsInput) {
            int base = Integer.parseInt(root[0]);
            String value = root[1];
            BigInteger decimalValue = new BigInteger(value, base);
            roots.add(decimalValue);
        }

        // Take first k roots
        List<BigInteger> selectedRoots = roots.subList(0, k);

        // Polynomial coefficients
        BigInteger[] coeffs = new BigInteger[k + 1];
        Arrays.fill(coeffs, BigInteger.ZERO);
        coeffs[0] = BigInteger.ONE; // leading coefficient

        for (BigInteger root : selectedRoots) {
            BigInteger[] newCoeffs = new BigInteger[coeffs.length];
            Arrays.fill(newCoeffs, BigInteger.ZERO);

            for (int i = 0; i < coeffs.length - 1; i++) {
                newCoeffs[i] = newCoeffs[i].add(coeffs[i]); // x*coeff
                newCoeffs[i + 1] = newCoeffs[i + 1].subtract(coeffs[i].multiply(root));
            }
            coeffs = newCoeffs;
        }

        // Print polynomial
        System.out.println("Polynomial Coefficients:");
        for (BigInteger coeff : coeffs) {
            System.out.print(coeff + " ");
        }
        System.out.println();
    }
}
