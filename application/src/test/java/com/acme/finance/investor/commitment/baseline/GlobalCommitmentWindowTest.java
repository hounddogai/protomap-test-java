package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowTest {
    @Test
    void startsInDraft() {
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("code-726", "title-662");
        assertEquals(GlobalCommitmentWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("code-726", "title-662");
        try {
            item.moveTo(GlobalCommitmentWindowStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCommitmentWindowStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("code-726", "title-662");
        item.setStatus(GlobalCommitmentWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCommitmentWindowStatus.DRAFT), "move");
    }
}
