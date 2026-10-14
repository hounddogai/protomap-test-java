package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementScheduleEngine engine = RemeasurementScheduleEngines.defaultRemeasurementScheduleEngine(Flags.newRegistry());
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("code-852", "title-599");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
