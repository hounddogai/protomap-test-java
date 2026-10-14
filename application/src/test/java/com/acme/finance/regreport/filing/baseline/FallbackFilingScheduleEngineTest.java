package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFilingScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackFilingScheduleEngine engine = FallbackFilingScheduleEngines.defaultFallbackFilingScheduleEngine();
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
