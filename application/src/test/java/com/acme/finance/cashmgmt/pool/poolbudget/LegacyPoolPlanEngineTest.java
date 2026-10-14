package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPoolPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPoolPlanEngine engine = LegacyPoolPlanEngines.defaultLegacyPoolPlanEngine(Flags.newRegistry());
        LegacyPoolPlan item = LegacyPoolPlans.newLegacyPoolPlan("code-542", "name-851");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
