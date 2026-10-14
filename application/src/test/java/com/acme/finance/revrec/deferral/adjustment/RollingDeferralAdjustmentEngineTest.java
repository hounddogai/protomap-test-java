package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingDeferralAdjustmentEngine engine = RollingDeferralAdjustmentEngines.defaultRollingDeferralAdjustmentEngine();
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("code-632", "label-302");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
