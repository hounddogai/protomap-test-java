package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionTest {
    @Test
    void startsInNew() {
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("code-818", "title-960");
        assertEquals(DefaultPerformanceObligationExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("code-818", "title-960");
        try {
            item.moveTo(DefaultPerformanceObligationExceptionStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPerformanceObligationExceptionStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("code-818", "title-960");
        item.setStatus(DefaultPerformanceObligationExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPerformanceObligationExceptionStatus.NEW), "move");
    }
}
