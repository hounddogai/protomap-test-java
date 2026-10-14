package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseScoreTest {
    @Test
    void startsInDraft() {
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        assertEquals(LeaseScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        try {
            item.moveTo(LeaseScoreStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseScoreStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        item.setStatus(LeaseScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseScoreStatus.DRAFT), "move");
    }
}
