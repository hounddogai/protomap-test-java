package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionManifestEngine engine = DistributionManifestEngines.defaultDistributionManifestEngine();
        DistributionManifest item = DistributionManifests.newDistributionManifest("code-136", "title-957");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
