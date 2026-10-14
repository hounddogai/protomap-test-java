package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentLedgerTest {
    @Test
    void startsInProposed() {
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("code-595", "title-459");
        assertEquals(CommitmentLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("code-595", "title-459");
        try {
            item.moveTo(CommitmentLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CommitmentLedger item = CommitmentLedgers.newCommitmentLedger("code-595", "title-459");
        item.setStatus(CommitmentLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentLedgerStatus.PROPOSED), "move");
    }
}
