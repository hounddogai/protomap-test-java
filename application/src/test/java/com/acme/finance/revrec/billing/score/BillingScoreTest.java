package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingScoreTest {
    @Test
    void startsInRequested() {
        BillingScore item = BillingScores.newBillingScore("code-91", "label-818");
        assertEquals(BillingScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BillingScore item = BillingScores.newBillingScore("code-91", "label-818");
        try {
            item.moveTo(BillingScoreStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingScoreStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingScore item = BillingScores.newBillingScore("code-91", "label-818");
        item.setStatus(BillingScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingScoreStatus.REQUESTED), "move");
    }
}
