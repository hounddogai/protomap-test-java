package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepAssignmentEngine engine = SweepAssignmentEngines.defaultSweepAssignmentEngine();
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
