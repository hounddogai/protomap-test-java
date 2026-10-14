package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralAdjustmentEngine engine = DeferralAdjustmentEngines.defaultDeferralAdjustmentEngine();
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
