package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualScheduleEngine engine = AccrualScheduleEngines.defaultAccrualScheduleEngine(Flags.newRegistry());
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("code-264", "title-113");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
