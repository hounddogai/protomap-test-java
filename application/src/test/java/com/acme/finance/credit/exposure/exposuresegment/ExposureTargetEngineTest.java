package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureTargetEngine engine = ExposureTargetEngines.defaultExposureTargetEngine();
        ExposureTarget item = ExposureTargets.newExposureTarget("code-927", "label-204");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
