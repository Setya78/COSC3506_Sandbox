import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;



public class AdvancedCalculatorTest {
	
	private AdvancedCalculator calc;
	
	@Before
	public void setUp() {
		
		calc = new AdvancedCalculator();
	}
	
	
	//Test for a.Power
	@Test
	public void testPowerPositiveExponent() {
		double result = calc.power(2,3);
		assertEquals(8.0, result, 0.0001);
		
	}
	
	@Test
	public void testPowerNegativeExponent() {
		double result = calc.power(2,-3);
		assertEquals(0.125, result, 0.0001);
		
	}
	@Test(expected = ArithmeticException.class)							
	public void testPowerZeroNegativeExponentThrowsException() {		
		calc.power(0, -1);												
	}													
	
	
	//Test for b.SquareRoot
	@Test
	public void testSquareRootPostive() {
		double result = calc.squareRoot(9);
		assertEquals(3.0, result, 0.0001);
		
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testSquareRootNegativeExponentThrowsException() {
		calc.squareRoot(-4);
	}
	
	//Test for c.isPrime
	@Test
	public void testIsPrimeWithPrimeNumbers() {
		assertTrue(calc.isPrime(13));
		assertTrue(calc.isPrime(29));
		
	}
	
	public void testIsPrimeWithNonPrimeNumbers() {
		assertTrue(calc.isPrime(10));
		assertTrue(calc.isPrime(1));
		
	}
	
	//Test for d.Factorial
	@Test
	public void testFactorialOfFive() {
		long result = calc.factorial(5);
		assertEquals(120L, result);
		
	}

		@Test
		public void testFactorialOfZero() {
			long result = calc.factorial(0);
			assertEquals(1L, result);
			
		}
		
		@Test(expected = IllegalArgumentException.class)
		public void testFactorialNegativeThrowsException() {
			long result = calc.factorial(-3);
			
		}
		
		@Test
		public void testFactorialOfTwenty() {
			long result = calc.factorial(20);
			assertEquals(2432902008176640000L, result);
			
		}
	
}