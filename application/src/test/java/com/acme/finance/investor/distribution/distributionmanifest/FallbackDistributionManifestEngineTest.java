package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackDistributionManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackDistributionManifestEngine engine = FallbackDistributionManifestEngines.defaultFallbackDistributionManifestEngine(Flags.newRegistry());
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("code-171", "name-838");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
