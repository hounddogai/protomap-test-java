package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseNoticeTest {
    @Test
    void startsInDraft() {
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("code-313", "name-698");
        assertEquals(PeriodCloseNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("code-313", "name-698");
        try {
            item.moveTo(PeriodCloseNoticeStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseNoticeStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("code-313", "name-698");
        item.setStatus(PeriodCloseNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseNoticeStatus.DRAFT), "move");
    }
}
