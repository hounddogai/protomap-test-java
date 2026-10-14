package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptVarianceTest {
    @Test
    void startsInDraft() {
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("code-844", "label-736");
        assertEquals(ReceiptVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("code-844", "label-736");
        try {
            item.moveTo(ReceiptVarianceStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptVarianceStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("code-844", "label-736");
        item.setStatus(ReceiptVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptVarianceStatus.DRAFT), "move");
    }
}
