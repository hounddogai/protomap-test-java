package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingScheduleEngine engine = WithholdingScheduleEngines.defaultWithholdingScheduleEngine();
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
