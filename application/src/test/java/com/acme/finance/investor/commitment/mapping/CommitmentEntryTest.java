package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentEntryTest {
    @Test
    void startsInOpen() {
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        assertEquals(CommitmentEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        try {
            item.moveTo(CommitmentEntryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentEntryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        item.setStatus(CommitmentEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentEntryStatus.OPEN), "move");
    }
}
