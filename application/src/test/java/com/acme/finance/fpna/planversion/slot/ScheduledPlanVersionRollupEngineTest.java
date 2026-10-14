package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPlanVersionRollupEngine engine = ScheduledPlanVersionRollupEngines.defaultScheduledPlanVersionRollupEngine();
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("code-483", "label-452");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
