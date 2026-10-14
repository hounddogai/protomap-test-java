package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultCashPositionAssignmentEngine engine = DefaultCashPositionAssignmentEngines.defaultDefaultCashPositionAssignmentEngine();
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("code-394", "label-276");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
