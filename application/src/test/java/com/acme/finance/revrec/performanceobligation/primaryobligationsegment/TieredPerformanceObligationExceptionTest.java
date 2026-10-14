package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionTest {
    @Test
    void startsInDraft() {
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("code-586", "name-891");
        assertEquals(TieredPerformanceObligationExceptionStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("code-586", "name-891");
        try {
            item.moveTo(TieredPerformanceObligationExceptionStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPerformanceObligationExceptionStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("code-586", "name-891");
        item.setStatus(TieredPerformanceObligationExceptionStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPerformanceObligationExceptionStatus.DRAFT), "move");
    }
}
