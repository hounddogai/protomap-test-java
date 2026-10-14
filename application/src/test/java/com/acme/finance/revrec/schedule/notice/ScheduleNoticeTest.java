package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleNoticeTest {
    @Test
    void startsInOpen() {
        ScheduleNotice item = ScheduleNotices.newScheduleNotice("code-154", "name-263");
        assertEquals(ScheduleNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ScheduleNotice item = ScheduleNotices.newScheduleNotice("code-154", "name-263");
        try {
            item.moveTo(ScheduleNoticeStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleNoticeStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduleNotice item = ScheduleNotices.newScheduleNotice("code-154", "name-263");
        item.setStatus(ScheduleNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleNoticeStatus.OPEN), "move");
    }
}
