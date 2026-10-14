package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingStandalonePriceReviewEngine engine = RollingStandalonePriceReviewEngines.defaultRollingStandalonePriceReviewEngine(Flags.newRegistry());
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
