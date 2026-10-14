package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementTargetEngine engine = RemeasurementTargetEngines.defaultRemeasurementTargetEngine();
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("code-817", "title-79");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
