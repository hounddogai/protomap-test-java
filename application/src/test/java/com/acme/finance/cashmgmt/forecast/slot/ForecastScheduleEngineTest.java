package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ForecastScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastScheduleEngine engine = ForecastScheduleEngines.defaultForecastScheduleEngine(Flags.newRegistry());
        ForecastSchedule item = ForecastSchedules.newForecastSchedule("code-169", "name-302");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
