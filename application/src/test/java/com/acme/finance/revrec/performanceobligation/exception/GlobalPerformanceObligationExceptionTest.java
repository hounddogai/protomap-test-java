package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionTest {
    @Test
    void startsInNew() {
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        assertEquals(GlobalPerformanceObligationExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        try {
            item.moveTo(GlobalPerformanceObligationExceptionStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPerformanceObligationExceptionStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        item.setStatus(GlobalPerformanceObligationExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPerformanceObligationExceptionStatus.NEW), "move");
    }
}
