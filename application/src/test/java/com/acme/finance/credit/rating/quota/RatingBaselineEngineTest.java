package com.acme.finance.credit.rating.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingBaselineEngine engine = RatingBaselineEngines.defaultRatingBaselineEngine();
        RatingBaseline item = RatingBaselines.newRatingBaseline("code-391", "name-226");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
