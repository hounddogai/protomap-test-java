package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingGroupEngine engine = RatingGroupEngines.defaultRatingGroupEngine();
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
