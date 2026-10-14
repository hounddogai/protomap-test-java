package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastReviewEngine engine = ForecastReviewEngines.defaultForecastReviewEngine();
        ForecastReview item = ForecastReviews.newForecastReview("code-262", "label-384");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
