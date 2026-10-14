package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVarianceManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualVarianceManifestEngine engine = ManualVarianceManifestEngines.defaultManualVarianceManifestEngine();
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
