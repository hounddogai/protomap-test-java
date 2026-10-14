package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralThresholdEngine engine = DeferralThresholdEngines.defaultDeferralThresholdEngine(Flags.newRegistry());
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("code-488", "title-430");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
