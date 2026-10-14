package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalExposureManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalExposureManifestEngine engine = RegionalExposureManifestEngines.defaultRegionalExposureManifestEngine(Flags.newRegistry());
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
