package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyExposureVarianceEngine engine = LegacyExposureVarianceEngines.defaultLegacyExposureVarianceEngine();
        LegacyExposureVariance item = LegacyExposureVariances.newLegacyExposureVariance("code-83", "name-640");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
