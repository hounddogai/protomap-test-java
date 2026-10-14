package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleTargetEngine engine = ScheduleTargetEngines.defaultScheduleTargetEngine(Flags.newRegistry());
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("code-732", "name-735");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
