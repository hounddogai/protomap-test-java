package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptScoreTest {
    @Test
    void startsInOpen() {
        PrimaryReceiptScore item = PrimaryReceiptScores.newPrimaryReceiptScore("code-751", "label-589");
        assertEquals(PrimaryReceiptScoreStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PrimaryReceiptScore item = PrimaryReceiptScores.newPrimaryReceiptScore("code-751", "label-589");
        try {
            item.moveTo(PrimaryReceiptScoreStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryReceiptScoreStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryReceiptScore item = PrimaryReceiptScores.newPrimaryReceiptScore("code-751", "label-589");
        item.setStatus(PrimaryReceiptScoreStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryReceiptScoreStatus.OPEN), "move");
    }
}
