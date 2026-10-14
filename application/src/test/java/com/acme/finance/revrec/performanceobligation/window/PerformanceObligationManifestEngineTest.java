package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationManifestEngine engine = PerformanceObligationManifestEngines.defaultPerformanceObligationManifestEngine(Flags.newRegistry());
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
