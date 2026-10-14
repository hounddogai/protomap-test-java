package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationExceptionTest {
    @Test
    void startsInRequested() {
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        assertEquals(LegacyAllocationExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        try {
            item.moveTo(LegacyAllocationExceptionStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAllocationExceptionStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        item.setStatus(LegacyAllocationExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAllocationExceptionStatus.REQUESTED), "move");
    }
}
