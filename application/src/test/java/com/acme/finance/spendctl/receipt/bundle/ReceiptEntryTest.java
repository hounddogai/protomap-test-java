package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptEntryTest {
    @Test
    void startsInOpen() {
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("code-290", "name-461");
        assertEquals(ReceiptEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("code-290", "name-461");
        try {
            item.moveTo(ReceiptEntryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptEntryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("code-290", "name-461");
        item.setStatus(ReceiptEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptEntryStatus.OPEN), "move");
    }
}
