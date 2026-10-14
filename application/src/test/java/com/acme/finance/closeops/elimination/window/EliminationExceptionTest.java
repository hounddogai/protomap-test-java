package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationExceptionTest {
    @Test
    void startsInNew() {
        EliminationException item = EliminationExceptions.newEliminationException("code-503", "name-689");
        assertEquals(EliminationExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        EliminationException item = EliminationExceptions.newEliminationException("code-503", "name-689");
        try {
            item.moveTo(EliminationExceptionStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationExceptionStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        EliminationException item = EliminationExceptions.newEliminationException("code-503", "name-689");
        item.setStatus(EliminationExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationExceptionStatus.NEW), "move");
    }
}
