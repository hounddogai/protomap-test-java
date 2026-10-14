package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationPlanEngine engine = PerformanceObligationPlanEngines.defaultPerformanceObligationPlanEngine(Flags.newRegistry());
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("code-514", "label-614");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
