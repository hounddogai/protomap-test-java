package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavExceptionTest {
    @Test
    void startsInRequested() {
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        assertEquals(NavExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        try {
            item.moveTo(NavExceptionStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavExceptionStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        item.setStatus(NavExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavExceptionStatus.REQUESTED), "move");
    }
}
