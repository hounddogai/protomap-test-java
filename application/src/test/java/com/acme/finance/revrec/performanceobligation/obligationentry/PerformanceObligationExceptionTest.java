package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionTest {
    @Test
    void startsInCreated() {
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("code-888", "label-716");
        assertEquals(PerformanceObligationExceptionStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("code-888", "label-716");
        try {
            item.moveTo(PerformanceObligationExceptionStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationExceptionStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("code-888", "label-716");
        item.setStatus(PerformanceObligationExceptionStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationExceptionStatus.CREATED), "move");
    }
}
