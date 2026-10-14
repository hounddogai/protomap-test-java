package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentWindowTest {
    @Test
    void startsInNew() {
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("code-587", "name-699");
        assertEquals(CommitmentWindowStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("code-587", "name-699");
        try {
            item.moveTo(CommitmentWindowStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentWindowStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("code-587", "name-699");
        item.setStatus(CommitmentWindowStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentWindowStatus.NEW), "move");
    }
}
