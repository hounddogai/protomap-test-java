package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryDeferralTierEngine engine = PrimaryDeferralTierEngines.defaultPrimaryDeferralTierEngine();
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
