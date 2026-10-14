package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitManifestEngine engine = SpendLimitManifestEngines.defaultSpendLimitManifestEngine();
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("code-630", "label-145");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
