package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleOverrideEngine engine = ScheduleOverrideEngines.defaultScheduleOverrideEngine(Flags.newRegistry());
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("code-274", "label-574");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
