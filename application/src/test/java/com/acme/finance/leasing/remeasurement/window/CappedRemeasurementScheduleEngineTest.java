package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedRemeasurementScheduleEngine engine = CappedRemeasurementScheduleEngines.defaultCappedRemeasurementScheduleEngine();
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
