package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationExceptionTest {
    @Test
    void startsInOpen() {
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("code-721", "title-844");
        assertEquals(PendingEliminationExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("code-721", "title-844");
        try {
            item.moveTo(PendingEliminationExceptionStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingEliminationExceptionStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("code-721", "title-844");
        item.setStatus(PendingEliminationExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingEliminationExceptionStatus.OPEN), "move");
    }
}
