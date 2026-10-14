package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDraftTest {
    @Test
    void startsInOpen() {
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("code-203", "label-236");
        assertEquals(CommitmentDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("code-203", "label-236");
        try {
            item.moveTo(CommitmentDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("code-203", "label-236");
        item.setStatus(CommitmentDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentDraftStatus.OPEN), "move");
    }
}
