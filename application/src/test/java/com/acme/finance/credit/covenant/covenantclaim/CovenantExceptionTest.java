package com.acme.finance.credit.covenant.covenantclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantExceptionTest {
    @Test
    void startsInRequested() {
        CovenantException item = CovenantExceptions.newCovenantException("code-348", "title-474");
        assertEquals(CovenantExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CovenantException item = CovenantExceptions.newCovenantException("code-348", "title-474");
        try {
            item.moveTo(CovenantExceptionStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantExceptionStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CovenantException item = CovenantExceptions.newCovenantException("code-348", "title-474");
        item.setStatus(CovenantExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantExceptionStatus.REQUESTED), "move");
    }
}
