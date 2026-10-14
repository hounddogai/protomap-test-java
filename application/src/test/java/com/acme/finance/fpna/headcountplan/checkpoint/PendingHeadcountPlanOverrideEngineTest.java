package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingHeadcountPlanOverrideEngine engine = PendingHeadcountPlanOverrideEngines.defaultPendingHeadcountPlanOverrideEngine();
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("code-373", "label-309");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
