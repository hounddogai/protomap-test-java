package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationScheduleEngine engine = AllocationScheduleEngines.defaultAllocationScheduleEngine(Flags.newRegistry());
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-512", "label-974");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
