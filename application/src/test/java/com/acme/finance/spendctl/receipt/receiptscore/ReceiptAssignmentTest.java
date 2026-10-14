package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAssignmentTest {
    @Test
    void startsInIdle() {
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("code-179", "title-183");
        assertEquals(ReceiptAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("code-179", "title-183");
        try {
            item.moveTo(ReceiptAssignmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptAssignmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("code-179", "title-183");
        item.setStatus(ReceiptAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptAssignmentStatus.IDLE), "move");
    }
}
