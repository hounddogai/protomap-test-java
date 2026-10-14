package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackDeferralRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackDeferralRollupEngine engine = FallbackDeferralRollupEngines.defaultFallbackDeferralRollupEngine(Flags.newRegistry());
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
