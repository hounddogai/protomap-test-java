package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardNoticeTest {
    @Test
    void startsInRequested() {
        PurchaseCardNotice item = PurchaseCardNotices.newPurchaseCardNotice("code-852", "title-232");
        assertEquals(PurchaseCardNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PurchaseCardNotice item = PurchaseCardNotices.newPurchaseCardNotice("code-852", "title-232");
        try {
            item.moveTo(PurchaseCardNoticeStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardNoticeStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PurchaseCardNotice item = PurchaseCardNotices.newPurchaseCardNotice("code-852", "title-232");
        item.setStatus(PurchaseCardNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardNoticeStatus.REQUESTED), "move");
    }
}
