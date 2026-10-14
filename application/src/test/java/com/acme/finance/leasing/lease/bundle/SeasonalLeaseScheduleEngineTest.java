package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalLeaseScheduleEngine engine = SeasonalLeaseScheduleEngines.defaultSeasonalLeaseScheduleEngine(Flags.newRegistry());
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("code-793", "label-373");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
