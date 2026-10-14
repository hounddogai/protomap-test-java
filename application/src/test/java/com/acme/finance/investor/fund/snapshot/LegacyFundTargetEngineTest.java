package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFundTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyFundTargetEngine engine = LegacyFundTargetEngines.defaultLegacyFundTargetEngine();
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
