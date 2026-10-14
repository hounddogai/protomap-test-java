package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentClaimTest {
    @Test
    void startsInRequested() {
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("code-771", "title-457");
        assertEquals(CommitmentClaimStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("code-771", "title-457");
        try {
            item.moveTo(CommitmentClaimStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentClaimStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("code-771", "title-457");
        item.setStatus(CommitmentClaimStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentClaimStatus.REQUESTED), "move");
    }
}
