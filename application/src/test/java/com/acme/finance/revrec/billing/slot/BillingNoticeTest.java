package com.acme.finance.revrec.billing.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingNoticeTest {
    @Test
    void startsInPlanned() {
        BillingNotice item = BillingNotices.newBillingNotice("code-516", "title-278");
        assertEquals(BillingNoticeStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BillingNotice item = BillingNotices.newBillingNotice("code-516", "title-278");
        try {
            item.moveTo(BillingNoticeStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingNoticeStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BillingNotice item = BillingNotices.newBillingNotice("code-516", "title-278");
        item.setStatus(BillingNoticeStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingNoticeStatus.PLANNED), "move");
    }
}
