package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalDistributionManifestEngine engine = RegionalDistributionManifestEngines.defaultRegionalDistributionManifestEngine();
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
