package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptRecordTest {
    @Test
    void startsInPlanned() {
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("code-664", "label-610");
        assertEquals(ReceiptRecordStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("code-664", "label-610");
        try {
            item.moveTo(ReceiptRecordStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptRecordStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("code-664", "label-610");
        item.setStatus(ReceiptRecordStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptRecordStatus.PLANNED), "move");
    }
}
