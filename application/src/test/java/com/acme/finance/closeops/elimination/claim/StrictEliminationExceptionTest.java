package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictEliminationExceptionTest {
    @Test
    void startsInCreated() {
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        assertEquals(StrictEliminationExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        try {
            item.moveTo(StrictEliminationExceptionStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictEliminationExceptionStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        item.setStatus(StrictEliminationExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictEliminationExceptionStatus.CREATED), "move");
    }
}
