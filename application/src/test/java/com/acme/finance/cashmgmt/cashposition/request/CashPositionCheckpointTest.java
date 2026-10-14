package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionCheckpointTest {
    @Test
    void startsInOpen() {
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("code-270", "label-339");
        assertEquals(CashPositionCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("code-270", "label-339");
        try {
            item.moveTo(CashPositionCheckpointStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionCheckpointStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("code-270", "label-339");
        item.setStatus(CashPositionCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionCheckpointStatus.OPEN), "move");
    }
}
