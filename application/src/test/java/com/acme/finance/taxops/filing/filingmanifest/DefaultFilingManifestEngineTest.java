package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFilingManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultFilingManifestEngine engine = DefaultFilingManifestEngines.defaultDefaultFilingManifestEngine();
        DefaultFilingManifest item = DefaultFilingManifests.newDefaultFilingManifest("code-901", "name-890");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
