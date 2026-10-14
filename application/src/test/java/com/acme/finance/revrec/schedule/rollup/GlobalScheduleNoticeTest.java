package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeTest {
    @Test
    void startsInRequested() {
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("code-549", "title-549");
        assertEquals(GlobalScheduleNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("code-549", "title-549");
        try {
            item.moveTo(GlobalScheduleNoticeStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalScheduleNoticeStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("code-549", "title-549");
        item.setStatus(GlobalScheduleNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalScheduleNoticeStatus.REQUESTED), "move");
    }
}
