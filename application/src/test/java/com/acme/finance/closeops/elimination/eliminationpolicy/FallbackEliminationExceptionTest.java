package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionTest {
    @Test
    void startsInOpen() {
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("code-583", "label-275");
        assertEquals(FallbackEliminationExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("code-583", "label-275");
        try {
            item.moveTo(FallbackEliminationExceptionStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackEliminationExceptionStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("code-583", "label-275");
        item.setStatus(FallbackEliminationExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackEliminationExceptionStatus.OPEN), "move");
    }
}
