package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBaselineTest {
    @Test
    void startsInPlanned() {
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("code-255", "label-723");
        assertEquals(ReceiptBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("code-255", "label-723");
        try {
            item.moveTo(ReceiptBaselineStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptBaselineStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("code-255", "label-723");
        item.setStatus(ReceiptBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptBaselineStatus.PLANNED), "move");
    }
}
