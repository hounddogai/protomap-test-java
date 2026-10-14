package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverReviewEngine engine = DriverReviewEngines.defaultDriverReviewEngine(Flags.newRegistry());
        DriverReview item = DriverReviews.newDriverReview("code-476", "name-419");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
