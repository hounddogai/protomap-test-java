package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureThresholdEngine engine = ExposureThresholdEngines.defaultExposureThresholdEngine(Flags.newRegistry());
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("code-964", "label-257");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
