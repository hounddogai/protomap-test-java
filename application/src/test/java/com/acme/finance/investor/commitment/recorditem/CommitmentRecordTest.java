package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentRecordTest {
    @Test
    void startsInOpen() {
        CommitmentRecord item = CommitmentRecords.newCommitmentRecord("code-433", "name-559");
        assertEquals(CommitmentRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CommitmentRecord item = CommitmentRecords.newCommitmentRecord("code-433", "name-559");
        try {
            item.moveTo(CommitmentRecordStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentRecordStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CommitmentRecord item = CommitmentRecords.newCommitmentRecord("code-433", "name-559");
        item.setStatus(CommitmentRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentRecordStatus.OPEN), "move");
    }
}
