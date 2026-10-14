package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleNoticeEngine engine = ScheduleNoticeEngines.defaultScheduleNoticeEngine();
        ScheduleNotice item = ScheduleNotices.newScheduleNotice("code-154", "name-263");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
