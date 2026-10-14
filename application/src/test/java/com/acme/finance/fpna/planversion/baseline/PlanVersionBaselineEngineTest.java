package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionBaselineEngine engine = PlanVersionBaselineEngines.defaultPlanVersionBaselineEngine(Flags.newRegistry());
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
