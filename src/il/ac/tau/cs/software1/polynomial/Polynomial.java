package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
    private double[] coeffs;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coeffs = new double[] {0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		int last = coefficients.length - 1 ;
		while (last > 0 && coefficients[last] == 0.0){
			last -- ;
		}
		this.coeffs = new double [last +1];
		for (int i=0 ;i <= last ; i++){
			this.coeffs[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		return this.coeffs.length - 1;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		if ( n >= this.coeffs.length){
			return 0.0;
		}
		
		return this.coeffs[n];
	}
    /*A helper function that removes unnecessary zeros from 
	the end of the array */
	private void trimTrailingZeros() {
    int last = this.coeffs.length - 1;
    while (last > 0 && this.coeffs[last] == 0.0) {
        last--;
    }
    if (last != this.coeffs.length - 1) {
        double[] trimmed = new double[last + 1];
        for (int i = 0; i <= last; i++) {
            trimmed[i] = this.coeffs[i];
        }
        this.coeffs = trimmed;
    }
    }

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (n >=this.coeffs.length && c == 0.0){return;}
		if (n >=this.coeffs.length){
			double[] updated = new double[n + 1];
			for (int i = 0; i < this.coeffs.length; i++){
				updated[i] = this.coeffs[i];
			}
			this.coeffs = updated;
		}
		this.coeffs[n] = c;
		trimTrailingZeros();
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		int maxDeg = Math.max(this.getDegree(),polynomial.getDegree());
		double[] sumCoeffs = new double[maxDeg + 1];
		for (int i=0 ; i<= maxDeg ; i++){
			sumCoeffs[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sumCoeffs);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		if(a == 0.0){
			return new Polynomial();
		}

			double[] res = new double[this.coeffs.length];
			for (int i=0 ; i<=this.coeffs.length - 1 ; i++){
				res[i] = this.coeffs[i]*a;
			}
		
		return new Polynomial(res);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double result = 0.0;
		for (int i = this.coeffs.length -1 ; i>=0 ;i--){
			result = result * x + this.coeffs[i];
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if (this.coeffs.length <= 1){
			return new Polynomial();
		}
		double[] deriv = new double[this.coeffs.length - 1];
		for(int i=1 ; i<= this.coeffs.length -1; i++){
			deriv[i - 1] = i * this.coeffs[i];
		}
		return new Polynomial(deriv);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial firstDeriv = this.getFirstDerivation();
		Polynomial secondDeriv = firstDeriv.getFirstDerivation();
		return firstDeriv.computePolynomial(x) == 0.0 && secondDeriv.computePolynomial(x) != 0.0;
	}
}
