package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentTierTest {
    @Test
    void startsInRequested() {
        CommitmentTier item = CommitmentTiers.newCommitmentTier("code-70", "label-699");
        assertEquals(CommitmentTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CommitmentTier item = CommitmentTiers.newCommitmentTier("code-70", "label-699");
        try {
            item.moveTo(CommitmentTierStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentTierStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentTier item = CommitmentTiers.newCommitmentTier("code-70", "label-699");
        item.setStatus(CommitmentTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentTierStatus.REQUESTED), "move");
    }
}
