package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients; // coefficients[i] is the coefficient of x^i
	private int degree; // the largest exponent whose coefficient is not 0

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		this.degree = 0;
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
			if (coefficients[i] != 0) { // the degree is the largest exponent whose coefficient is not 0
				this.degree = i;
			}
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= this.coefficients.length) {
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
		if (n >= this.coefficients.length) { // if n is larger than the current size of the coefficients array, we need to resize it
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i < this.coefficients.length; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			this.coefficients = newCoefficients;
		}
		this.coefficients[n] = c; // set the coefficient of x^n to c
		if (c != 0 && n > this.degree) { // if c is not 0 and n is larger than the current degree, update the degree
			this.degree = n;
		} else if (c == 0 && n == this.degree) { // if c is 0 and n is the current degree, we need to find the new degree
			while (this.degree > 0 && this.coefficients[this.degree] == 0) {
				this.degree--;
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] newCoefficients = new double[Math.max(this.getDegree(), polynomial.getDegree()) + 1];
		for (int i = 0; i <= Math.max(this.getDegree(), polynomial.getDegree()); i++) { // for each exponent i, add the coefficients of x^i in both polynomials
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial sum = new Polynomial(newCoefficients); // create a new polynomial with the new coefficients
		return sum;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0) { // if a is 0, the result is the zero polynomial
			return new Polynomial();
		}
		double[] newCoefficients = new double[this.getDegree() + 1];
		for (int i = 0; i <= this.getDegree(); i++) { // for each exponent i, multiply the coefficient of x^i by a
			newCoefficients[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0.0;
		for (int i = 0; i <= this.getDegree(); i++) { // for each exponent i, add the value of the coefficient of x^i times x^i to the sum
			sum += this.getCoefficient(i) * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] newCoefficients = new double[Math.max(1, this.getDegree())]; // the first derivative's degree is at most this polynomial's degree - 1, but we need at least one coefficient for the zero polynomial
		for (int i = 1; i <= this.getDegree(); i++) { // for each exponent i, set the coefficient of x^(i-1) in the first derivative to i times the coefficient of x^i in this polynomial
			newCoefficients[i - 1] = i * this.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation(); // get the first two derivatives
		return firstDerivative.computePolynomial(x) == 0 && secondDerivative.computePolynomial(x) != 0; // preform the test for extrema
	}
}
