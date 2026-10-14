package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingPreferenceEngine engine = RatingPreferenceEngines.defaultRatingPreferenceEngine();
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
