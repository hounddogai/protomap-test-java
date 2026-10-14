package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPerformanceObligationPlanEngine engine = StrictPerformanceObligationPlanEngines.defaultStrictPerformanceObligationPlanEngine(Flags.newRegistry());
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("code-563", "title-68");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
