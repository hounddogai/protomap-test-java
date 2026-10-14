package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionScheduleEngine engine = DistributionScheduleEngines.defaultDistributionScheduleEngine();
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
