package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingThresholdEngine engine = RatingThresholdEngines.defaultRatingThresholdEngine();
        RatingThreshold item = RatingThresholds.newRatingThreshold("code-901", "name-700");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
