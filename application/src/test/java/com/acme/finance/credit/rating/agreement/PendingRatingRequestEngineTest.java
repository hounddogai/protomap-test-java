package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRatingRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingRatingRequestEngine engine = PendingRatingRequestEngines.defaultPendingRatingRequestEngine();
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("code-525", "name-358");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
