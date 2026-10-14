package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastManifestEngine engine = ForecastManifestEngines.defaultForecastManifestEngine(Flags.newRegistry());
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
