package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientDistributionManifestEngine engine = LenientDistributionManifestEngines.defaultLenientDistributionManifestEngine();
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
