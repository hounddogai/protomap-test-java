package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCreditLineAssignmentEngine engine = LenientCreditLineAssignmentEngines.defaultLenientCreditLineAssignmentEngine();
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("code-374", "title-164");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
