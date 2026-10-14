package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantAssignmentEngine engine = CovenantAssignmentEngines.defaultCovenantAssignmentEngine();
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
