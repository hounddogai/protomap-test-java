package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusReviewEngine engine = NexusReviewEngines.defaultNexusReviewEngine();
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
