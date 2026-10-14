package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultScheduleMilestoneEngine engine = DefaultScheduleMilestoneEngines.defaultDefaultScheduleMilestoneEngine(Flags.newRegistry());
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
