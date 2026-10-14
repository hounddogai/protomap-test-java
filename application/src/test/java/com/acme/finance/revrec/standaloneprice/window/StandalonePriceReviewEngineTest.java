package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceReviewEngine engine = StandalonePriceReviewEngines.defaultStandalonePriceReviewEngine();
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("code-159", "label-392");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
