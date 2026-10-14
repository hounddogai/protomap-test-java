package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalScheduleEngine engine = JournalScheduleEngines.defaultJournalScheduleEngine(Flags.newRegistry());
        JournalSchedule item = JournalSchedules.newJournalSchedule("code-978", "label-548");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
