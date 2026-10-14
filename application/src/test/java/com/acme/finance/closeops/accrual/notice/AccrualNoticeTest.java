package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualNoticeTest {
    @Test
    void startsInCreated() {
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        assertEquals(AccrualNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        try {
            item.moveTo(AccrualNoticeStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualNoticeStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualNotice item = AccrualNotices.newAccrualNotice("code-264", "label-823");
        item.setStatus(AccrualNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualNoticeStatus.CREATED), "move");
    }
}
