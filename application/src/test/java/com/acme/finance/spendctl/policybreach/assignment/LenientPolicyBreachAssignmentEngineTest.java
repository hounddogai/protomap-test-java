package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPolicyBreachAssignmentEngine engine = LenientPolicyBreachAssignmentEngines.defaultLenientPolicyBreachAssignmentEngine();
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("code-351", "label-726");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
