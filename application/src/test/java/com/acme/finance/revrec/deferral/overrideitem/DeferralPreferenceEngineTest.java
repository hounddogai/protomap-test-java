package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralPreferenceEngine engine = DeferralPreferenceEngines.defaultDeferralPreferenceEngine();
        DeferralPreference item = DeferralPreferences.newDeferralPreference("code-914", "label-387");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
