package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeTest {
    @Test
    void startsInCreated() {
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("code-813", "title-985");
        assertEquals(GlobalPeriodCloseNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("code-813", "title-985");
        try {
            item.moveTo(GlobalPeriodCloseNoticeStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPeriodCloseNoticeStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("code-813", "title-985");
        item.setStatus(GlobalPeriodCloseNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPeriodCloseNoticeStatus.CREATED), "move");
    }
}
