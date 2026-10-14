package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultForecastReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultForecastReviewEngine engine = DefaultForecastReviewEngines.defaultDefaultForecastReviewEngine(Flags.newRegistry());
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
