package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSegmentTest {
    @Test
    void startsInRequested() {
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("code-478", "label-181");
        assertEquals(CommitmentSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("code-478", "label-181");
        try {
            item.moveTo(CommitmentSegmentStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentSegmentStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("code-478", "label-181");
        item.setStatus(CommitmentSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentSegmentStatus.REQUESTED), "move");
    }
}
