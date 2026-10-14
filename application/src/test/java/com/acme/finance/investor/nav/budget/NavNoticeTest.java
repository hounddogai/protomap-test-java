package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavNoticeTest {
    @Test
    void startsInDraft() {
        NavNotice item = NavNotices.newNavNotice("code-481", "label-553");
        assertEquals(NavNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        NavNotice item = NavNotices.newNavNotice("code-481", "label-553");
        try {
            item.moveTo(NavNoticeStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavNoticeStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NavNotice item = NavNotices.newNavNotice("code-481", "label-553");
        item.setStatus(NavNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavNoticeStatus.DRAFT), "move");
    }
}
