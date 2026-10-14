package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptEstimateTest {
    @Test
    void startsInRequested() {
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("code-769", "title-186");
        assertEquals(ReceiptEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("code-769", "title-186");
        try {
            item.moveTo(ReceiptEstimateStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptEstimateStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("code-769", "title-186");
        item.setStatus(ReceiptEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptEstimateStatus.REQUESTED), "move");
    }
}
