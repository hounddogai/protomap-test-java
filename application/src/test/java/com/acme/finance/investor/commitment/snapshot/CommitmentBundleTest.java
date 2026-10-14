package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentBundleTest {
    @Test
    void startsInRequested() {
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        assertEquals(CommitmentBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        try {
            item.moveTo(CommitmentBundleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentBundleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        item.setStatus(CommitmentBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentBundleStatus.REQUESTED), "move");
    }
}
