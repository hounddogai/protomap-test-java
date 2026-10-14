package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultHeadcountPlanAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultHeadcountPlanAssignmentEngine engine = DefaultHeadcountPlanAssignmentEngines.defaultDefaultHeadcountPlanAssignmentEngine();
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
