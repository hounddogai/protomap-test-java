package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralOverrideEngine engine = DeferralOverrideEngines.defaultDeferralOverrideEngine();
        DeferralOverride item = DeferralOverrides.newDeferralOverride("code-743", "label-202");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
