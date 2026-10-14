package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleEntryEngine engine = ScheduleEntryEngines.defaultScheduleEntryEngine(Flags.newRegistry());
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("code-446", "title-692");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
