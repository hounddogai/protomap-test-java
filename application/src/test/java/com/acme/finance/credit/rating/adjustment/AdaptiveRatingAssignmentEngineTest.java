package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingAssignmentEngine engine = AdaptiveRatingAssignmentEngines.defaultAdaptiveRatingAssignmentEngine();
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
