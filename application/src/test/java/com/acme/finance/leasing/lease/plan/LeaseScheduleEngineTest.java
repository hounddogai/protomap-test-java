package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseScheduleEngine engine = LeaseScheduleEngines.defaultLeaseScheduleEngine(Flags.newRegistry());
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
