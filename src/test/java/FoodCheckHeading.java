import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class FoodCheckHeading extends FoodBaseTest{

    @Test
   public void CheckHeadingTest() {
        foodMain
                .open()
                .getHeadingText()
                .verifyHeadingText("QualIT");


    }
}
