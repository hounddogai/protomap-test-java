package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentScoreTest {
    @Test
    void startsInProposed() {
        CommitmentScore item = CommitmentScores.newCommitmentScore("code-605", "label-966");
        assertEquals(CommitmentScoreStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CommitmentScore item = CommitmentScores.newCommitmentScore("code-605", "label-966");
        try {
            item.moveTo(CommitmentScoreStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentScoreStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CommitmentScore item = CommitmentScores.newCommitmentScore("code-605", "label-966");
        item.setStatus(CommitmentScoreStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentScoreStatus.PROPOSED), "move");
    }
}
