package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientExposureManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientExposureManifestEngine engine = LenientExposureManifestEngines.defaultLenientExposureManifestEngine(Flags.newRegistry());
        LenientExposureManifest item = LenientExposureManifests.newLenientExposureManifest("code-175", "name-980");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
