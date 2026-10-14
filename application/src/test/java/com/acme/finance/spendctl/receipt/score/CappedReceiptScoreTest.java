package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedReceiptScoreTest {
    @Test
    void startsInNew() {
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("code-651", "name-398");
        assertEquals(CappedReceiptScoreStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("code-651", "name-398");
        try {
            item.moveTo(CappedReceiptScoreStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedReceiptScoreStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("code-651", "name-398");
        item.setStatus(CappedReceiptScoreStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedReceiptScoreStatus.NEW), "move");
    }
}
