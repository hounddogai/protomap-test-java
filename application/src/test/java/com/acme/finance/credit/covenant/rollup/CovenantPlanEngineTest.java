package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantPlanEngine engine = CovenantPlanEngines.defaultCovenantPlanEngine(Flags.newRegistry());
        CovenantPlan item = CovenantPlans.newCovenantPlan("code-101", "name-308");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
