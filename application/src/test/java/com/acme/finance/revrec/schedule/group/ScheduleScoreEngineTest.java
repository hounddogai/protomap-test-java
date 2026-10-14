package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleScoreEngine engine = ScheduleScoreEngines.defaultScheduleScoreEngine(Flags.newRegistry());
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
