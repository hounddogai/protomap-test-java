package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleMappingEngine engine = ScheduleMappingEngines.defaultScheduleMappingEngine(Flags.newRegistry());
        ScheduleMapping item = ScheduleMappings.newScheduleMapping("code-343", "title-538");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
