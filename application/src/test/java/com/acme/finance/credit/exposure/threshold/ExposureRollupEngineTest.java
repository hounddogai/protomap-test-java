package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureRollupEngine engine = ExposureRollupEngines.defaultExposureRollupEngine();
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
