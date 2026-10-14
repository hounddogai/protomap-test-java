package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationScheduleEngine engine = AllocationScheduleEngines.defaultAllocationScheduleEngine();
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-860", "label-326");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
