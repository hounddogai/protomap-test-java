package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDigestTest {
    @Test
    void startsInDraft() {
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("code-53", "title-770");
        assertEquals(CommitmentDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("code-53", "title-770");
        try {
            item.moveTo(CommitmentDigestStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentDigestStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("code-53", "title-770");
        item.setStatus(CommitmentDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentDigestStatus.DRAFT), "move");
    }
}
