package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackEliminationManifestEngine engine = FallbackEliminationManifestEngines.defaultFallbackEliminationManifestEngine();
        FallbackEliminationManifest item = FallbackEliminationManifests.newFallbackEliminationManifest("code-639", "name-150");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
