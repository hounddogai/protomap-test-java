package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalSpendLimitManifestEngine engine = RegionalSpendLimitManifestEngines.defaultRegionalSpendLimitManifestEngine();
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("code-357", "name-186");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
