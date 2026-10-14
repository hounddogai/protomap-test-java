package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingNavExceptionTest {
    @Test
    void startsInDraft() {
        PendingNavException item = PendingNavExceptions.newPendingNavException("code-300", "title-985");
        assertEquals(PendingNavExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PendingNavException item = PendingNavExceptions.newPendingNavException("code-300", "title-985");
        try {
            item.moveTo(PendingNavExceptionStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingNavExceptionStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingNavException item = PendingNavExceptions.newPendingNavException("code-300", "title-985");
        item.setStatus(PendingNavExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingNavExceptionStatus.DRAFT), "move");
    }
}
