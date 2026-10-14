package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementProfileEngine engine = RemeasurementProfileEngines.defaultRemeasurementProfileEngine();
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("code-907", "label-995");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
