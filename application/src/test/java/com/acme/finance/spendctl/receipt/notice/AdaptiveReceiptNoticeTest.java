package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptNoticeTest {
    @Test
    void startsInRequested() {
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("code-422", "name-99");
        assertEquals(AdaptiveReceiptNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("code-422", "name-99");
        try {
            item.moveTo(AdaptiveReceiptNoticeStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveReceiptNoticeStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("code-422", "name-99");
        item.setStatus(AdaptiveReceiptNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveReceiptNoticeStatus.REQUESTED), "move");
    }
}
