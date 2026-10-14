package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralRollupEngine engine = DeferralRollupEngines.defaultDeferralRollupEngine();
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
