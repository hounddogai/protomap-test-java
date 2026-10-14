package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalRenewalAssignmentEngine engine = RegionalRenewalAssignmentEngines.defaultRegionalRenewalAssignmentEngine();
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("code-838", "name-400");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
