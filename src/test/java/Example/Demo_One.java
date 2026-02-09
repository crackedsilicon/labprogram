package Example;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo_One {
	@Test
	public void testPass() {
		Assert.assertEquals(Demo.display(55), "pass");
	}
}
