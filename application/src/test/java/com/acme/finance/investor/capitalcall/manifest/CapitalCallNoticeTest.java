package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeTest {
    @Test
    void startsInDraft() {
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        assertEquals(CapitalCallNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        try {
            item.moveTo(CapitalCallNoticeStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallNoticeStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("code-613", "label-358");
        item.setStatus(CapitalCallNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallNoticeStatus.DRAFT), "move");
    }
}
