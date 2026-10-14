package com.acme.finance.credit.exposure.defaultexposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyExposureBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyExposureBundleEngine engine = LegacyExposureBundleEngines.defaultLegacyExposureBundleEngine(Flags.newRegistry());
        LegacyExposureBundle item = LegacyExposureBundles.newLegacyExposureBundle("code-331", "name-783");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
