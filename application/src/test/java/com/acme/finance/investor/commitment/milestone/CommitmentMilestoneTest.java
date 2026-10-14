package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentMilestoneTest {
    @Test
    void startsInOpen() {
        CommitmentMilestone item = CommitmentMilestones.newCommitmentMilestone("code-337", "name-149");
        assertEquals(CommitmentMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CommitmentMilestone item = CommitmentMilestones.newCommitmentMilestone("code-337", "name-149");
        try {
            item.moveTo(CommitmentMilestoneStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentMilestoneStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CommitmentMilestone item = CommitmentMilestones.newCommitmentMilestone("code-337", "name-149");
        item.setStatus(CommitmentMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentMilestoneStatus.OPEN), "move");
    }
}
