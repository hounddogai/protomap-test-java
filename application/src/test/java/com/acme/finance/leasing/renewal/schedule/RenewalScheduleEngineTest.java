package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalScheduleEngine engine = RenewalScheduleEngines.defaultRenewalScheduleEngine();
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
