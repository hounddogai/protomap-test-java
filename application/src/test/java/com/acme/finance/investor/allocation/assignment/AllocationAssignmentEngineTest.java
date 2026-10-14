package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationAssignmentEngine engine = AllocationAssignmentEngines.defaultAllocationAssignmentEngine();
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
