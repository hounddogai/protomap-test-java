package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseScoreTest {
    @Test
    void startsInDraft() {
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        assertEquals(RightOfUseScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        try {
            item.moveTo(RightOfUseScoreStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseScoreStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        item.setStatus(RightOfUseScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseScoreStatus.DRAFT), "move");
    }
}
