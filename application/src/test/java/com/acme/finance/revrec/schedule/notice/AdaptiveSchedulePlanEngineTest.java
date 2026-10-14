package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveSchedulePlanEngine engine = AdaptiveSchedulePlanEngines.defaultAdaptiveSchedulePlanEngine(Flags.newRegistry());
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
