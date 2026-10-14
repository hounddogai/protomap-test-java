package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackWithholdingExceptionTest {
    @Test
    void startsInDraft() {
        FallbackWithholdingException item = FallbackWithholdingExceptions.newFallbackWithholdingException("code-961", "name-3");
        assertEquals(FallbackWithholdingExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FallbackWithholdingException item = FallbackWithholdingExceptions.newFallbackWithholdingException("code-961", "name-3");
        try {
            item.moveTo(FallbackWithholdingExceptionStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackWithholdingExceptionStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackWithholdingException item = FallbackWithholdingExceptions.newFallbackWithholdingException("code-961", "name-3");
        item.setStatus(FallbackWithholdingExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackWithholdingExceptionStatus.DRAFT), "move");
    }
}
