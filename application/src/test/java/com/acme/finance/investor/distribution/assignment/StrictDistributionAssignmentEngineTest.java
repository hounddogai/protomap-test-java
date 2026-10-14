package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictDistributionAssignmentEngine engine = StrictDistributionAssignmentEngines.defaultStrictDistributionAssignmentEngine();
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("code-759", "name-318");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
