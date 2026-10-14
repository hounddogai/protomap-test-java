package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictScheduleNoticeTest {
    @Test
    void startsInProposed() {
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        assertEquals(StrictScheduleNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        try {
            item.moveTo(StrictScheduleNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictScheduleNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictScheduleNotice item = StrictScheduleNotices.newStrictScheduleNotice("code-556", "title-690");
        item.setStatus(StrictScheduleNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictScheduleNoticeStatus.PROPOSED), "move");
    }
}
