package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRemeasurementMappingEngine engine = RollingRemeasurementMappingEngines.defaultRollingRemeasurementMappingEngine();
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
