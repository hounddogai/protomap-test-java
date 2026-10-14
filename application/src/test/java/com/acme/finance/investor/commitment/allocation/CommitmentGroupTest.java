package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentGroupTest {
    @Test
    void startsInOpen() {
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("code-81", "name-508");
        assertEquals(CommitmentGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("code-81", "name-508");
        try {
            item.moveTo(CommitmentGroupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentGroupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("code-81", "name-508");
        item.setStatus(CommitmentGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentGroupStatus.OPEN), "move");
    }
}
