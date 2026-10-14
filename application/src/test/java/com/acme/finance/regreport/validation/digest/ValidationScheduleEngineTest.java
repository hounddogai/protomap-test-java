package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationScheduleEngine engine = ValidationScheduleEngines.defaultValidationScheduleEngine();
        ValidationSchedule item = ValidationSchedules.newValidationSchedule("code-42", "label-366");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
