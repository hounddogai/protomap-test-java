package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepExceptionTest {
    @Test
    void startsInNew() {
        SweepException item = SweepExceptions.newSweepException("code-34", "name-525");
        assertEquals(SweepExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        SweepException item = SweepExceptions.newSweepException("code-34", "name-525");
        try {
            item.moveTo(SweepExceptionStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepExceptionStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SweepException item = SweepExceptions.newSweepException("code-34", "name-525");
        item.setStatus(SweepExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepExceptionStatus.NEW), "move");
    }
}
