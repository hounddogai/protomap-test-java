package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingRecordEngine engine = AdaptiveRatingRecordEngines.defaultAdaptiveRatingRecordEngine();
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("code-671", "name-96");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
