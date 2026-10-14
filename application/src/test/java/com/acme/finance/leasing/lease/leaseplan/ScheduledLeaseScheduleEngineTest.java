package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledLeaseScheduleEngine engine = ScheduledLeaseScheduleEngines.defaultScheduledLeaseScheduleEngine(Flags.newRegistry());
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
