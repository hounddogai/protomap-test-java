package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackDeferralBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackDeferralBundleEngine engine = FallbackDeferralBundleEngines.defaultFallbackDeferralBundleEngine(Flags.newRegistry());
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
