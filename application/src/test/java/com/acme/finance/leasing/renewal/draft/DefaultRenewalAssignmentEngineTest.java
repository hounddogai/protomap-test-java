package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultRenewalAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultRenewalAssignmentEngine engine = DefaultRenewalAssignmentEngines.defaultDefaultRenewalAssignmentEngine();
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
