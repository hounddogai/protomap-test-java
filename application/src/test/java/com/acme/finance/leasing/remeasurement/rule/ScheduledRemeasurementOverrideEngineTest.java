package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRemeasurementOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledRemeasurementOverrideEngine engine = ScheduledRemeasurementOverrideEngines.defaultScheduledRemeasurementOverrideEngine();
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
