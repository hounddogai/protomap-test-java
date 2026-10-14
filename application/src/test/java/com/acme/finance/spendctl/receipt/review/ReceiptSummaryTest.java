package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSummaryTest {
    @Test
    void startsInIdle() {
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("code-876", "name-90");
        assertEquals(ReceiptSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("code-876", "name-90");
        try {
            item.moveTo(ReceiptSummaryStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptSummaryStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("code-876", "name-90");
        item.setStatus(ReceiptSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptSummaryStatus.IDLE), "move");
    }
}
