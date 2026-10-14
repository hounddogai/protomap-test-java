package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionAssignmentEngine engine = PlanVersionAssignmentEngines.defaultPlanVersionAssignmentEngine(Flags.newRegistry());
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("code-112", "label-45");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
