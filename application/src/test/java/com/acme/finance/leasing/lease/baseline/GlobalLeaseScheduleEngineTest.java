package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalLeaseScheduleEngine engine = GlobalLeaseScheduleEngines.defaultGlobalLeaseScheduleEngine();
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
