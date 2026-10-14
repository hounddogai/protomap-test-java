package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionAssignmentEngine engine = CashPositionAssignmentEngines.defaultCashPositionAssignmentEngine();
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
