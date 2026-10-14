package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionTest {
    @Test
    void startsInPlanned() {
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("code-911", "name-398");
        assertEquals(CapitalCallExceptionStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("code-911", "name-398");
        try {
            item.moveTo(CapitalCallExceptionStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallExceptionStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("code-911", "name-398");
        item.setStatus(CapitalCallExceptionStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallExceptionStatus.PLANNED), "move");
    }
}
