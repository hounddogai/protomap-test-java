package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleAllocationEngine engine = ScheduleAllocationEngines.defaultScheduleAllocationEngine(Flags.newRegistry());
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("code-725", "label-736");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
