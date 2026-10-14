package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictReceiptExceptionTest {
    @Test
    void startsInDraft() {
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("code-344", "name-80");
        assertEquals(StrictReceiptExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("code-344", "name-80");
        try {
            item.moveTo(StrictReceiptExceptionStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictReceiptExceptionStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("code-344", "name-80");
        item.setStatus(StrictReceiptExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictReceiptExceptionStatus.DRAFT), "move");
    }
}
