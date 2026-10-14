package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptGroupTest {
    @Test
    void startsInNew() {
        ReceiptGroup item = ReceiptGroups.newReceiptGroup("code-47", "label-304");
        assertEquals(ReceiptGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ReceiptGroup item = ReceiptGroups.newReceiptGroup("code-47", "label-304");
        try {
            item.moveTo(ReceiptGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReceiptGroup item = ReceiptGroups.newReceiptGroup("code-47", "label-304");
        item.setStatus(ReceiptGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptGroupStatus.NEW), "move");
    }
}
