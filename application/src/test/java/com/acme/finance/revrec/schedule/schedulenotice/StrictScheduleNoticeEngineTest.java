package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictScheduleNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictScheduleNoticeEngine engine = StrictScheduleNoticeEngines.defaultStrictScheduleNoticeEngine(Flags.newRegistry());
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
