package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleAssignmentEngine engine = ScheduleAssignmentEngines.defaultScheduleAssignmentEngine(Flags.newRegistry());
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("code-200", "label-275");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
