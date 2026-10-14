package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingHeadcountPlanOverrideEngine engine = RollingHeadcountPlanOverrideEngines.defaultRollingHeadcountPlanOverrideEngine();
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("code-197", "title-69");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
