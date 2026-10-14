package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSnapshotTest {
    @Test
    void startsInProposed() {
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("code-9", "title-794");
        assertEquals(CommitmentSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("code-9", "title-794");
        try {
            item.moveTo(CommitmentSnapshotStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentSnapshotStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CommitmentSnapshot item = CommitmentSnapshots.newCommitmentSnapshot("code-9", "title-794");
        item.setStatus(CommitmentSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentSnapshotStatus.PROPOSED), "move");
    }
}
