package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionTest {
    @Test
    void startsInProposed() {
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException(
                "code-953",
                "name-875");
        assertEquals(FallbackPerformanceObligationExceptionStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException(
                "code-953",
                "name-875");
        try {
            item.moveTo(FallbackPerformanceObligationExceptionStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPerformanceObligationExceptionStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException(
                "code-953",
                "name-875");
        item.setStatus(FallbackPerformanceObligationExceptionStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPerformanceObligationExceptionStatus.PROPOSED), "move");
    }
}
