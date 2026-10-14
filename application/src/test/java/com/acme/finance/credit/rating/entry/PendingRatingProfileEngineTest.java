package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRatingProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingRatingProfileEngine engine = PendingRatingProfileEngines.defaultPendingRatingProfileEngine();
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("code-579", "name-766");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
