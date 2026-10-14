package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingNoticeTest {
    @Test
    void startsInDraft() {
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("code-203", "name-529");
        assertEquals(RegionalBillingNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("code-203", "name-529");
        try {
            item.moveTo(RegionalBillingNoticeStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBillingNoticeStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("code-203", "name-529");
        item.setStatus(RegionalBillingNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBillingNoticeStatus.DRAFT), "move");
    }
}
