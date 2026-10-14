package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptNoticeTest {
    @Test
    void startsInIdle() {
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("code-879", "name-273");
        assertEquals(ReceiptNoticeStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("code-879", "name-273");
        try {
            item.moveTo(ReceiptNoticeStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptNoticeStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("code-879", "name-273");
        item.setStatus(ReceiptNoticeStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptNoticeStatus.IDLE), "move");
    }
}
