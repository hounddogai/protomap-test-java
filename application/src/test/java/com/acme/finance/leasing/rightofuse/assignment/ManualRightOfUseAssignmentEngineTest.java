package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRightOfUseAssignmentEngine engine = ManualRightOfUseAssignmentEngines.defaultManualRightOfUseAssignmentEngine();
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("code-85", "title-68");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
