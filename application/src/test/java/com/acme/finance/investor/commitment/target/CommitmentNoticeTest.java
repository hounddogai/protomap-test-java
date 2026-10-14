package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentNoticeTest {
    @Test
    void startsInProposed() {
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("code-540", "label-950");
        assertEquals(CommitmentNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("code-540", "label-950");
        try {
            item.moveTo(CommitmentNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("code-540", "label-950");
        item.setStatus(CommitmentNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentNoticeStatus.PROPOSED), "move");
    }
}
