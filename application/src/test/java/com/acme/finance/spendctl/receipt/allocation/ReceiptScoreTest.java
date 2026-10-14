package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptScoreTest {
    @Test
    void startsInCreated() {
        ReceiptScore item = ReceiptScores.newReceiptScore("code-912", "name-256");
        assertEquals(ReceiptScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ReceiptScore item = ReceiptScores.newReceiptScore("code-912", "name-256");
        try {
            item.moveTo(ReceiptScoreStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptScoreStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReceiptScore item = ReceiptScores.newReceiptScore("code-912", "name-256");
        item.setStatus(ReceiptScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptScoreStatus.CREATED), "move");
    }
}
