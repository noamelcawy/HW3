package il.ac.tau.cs.software1.polynomial;
import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int max = 0;
		for (int i = 0; i < this.coefficients.length; i++){
			if(coefficients[i]!= 0){
				max = i;

			}
		}

		return max;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n>this.getDegree()){
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n>=this.coefficients.length){
			this.coefficients = Arrays.copyOf(this.coefficients, n+1);
		}
		this.coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] a = this.coefficients.clone();
		double[] b = polynomial.coefficients.clone();
		int n = Math.max(a.length,b.length);
		double[] newco = new double[n];
		for (int i=0; i<n; i++){
			double curr = 0;
			if(i<a.length){
				curr += a[i];
			}
			if(i<b.length){
				curr += b[i];
			}
			newco[i] = curr;

		}
		
		return new Polynomial(newco);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] b = this.coefficients.clone();
		for (int i=0; i<b.length; i++){
			b[i] = b[i]*a;
		}

		return new Polynomial(b);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double y = 0;
		for(int i=0; i<=this.getDegree(); i++){
			y += this.coefficients[i]*Math.pow(x, i);
		}
		return y;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0){
			return new Polynomial();
		}
		double[] a = new double[this.getDegree()];
		for (int i =0; i<a.length; i++){
			a[i] = this.coefficients[i+1]*(i+1);

		}

		return new Polynomial(a);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = this.getFirstDerivation();
    	Polynomial second = first.getFirstDerivation();
    	return first.computePolynomial(x) == 0 && second.computePolynomial(x) != 0;
	}
}
