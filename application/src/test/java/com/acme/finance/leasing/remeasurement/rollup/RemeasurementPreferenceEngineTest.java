package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementPreferenceEngine engine = RemeasurementPreferenceEngines.defaultRemeasurementPreferenceEngine();
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("code-619", "title-611");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
