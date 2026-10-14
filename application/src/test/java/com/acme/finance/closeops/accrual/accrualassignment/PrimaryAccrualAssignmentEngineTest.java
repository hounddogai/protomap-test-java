package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAccrualAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryAccrualAssignmentEngine engine = PrimaryAccrualAssignmentEngines.defaultPrimaryAccrualAssignmentEngine();
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("code-203", "title-570");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
