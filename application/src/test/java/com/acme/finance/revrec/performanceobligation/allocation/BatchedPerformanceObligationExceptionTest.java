package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationExceptionTest {
    @Test
    void startsInProposed() {
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        assertEquals(BatchedPerformanceObligationExceptionStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        try {
            item.moveTo(BatchedPerformanceObligationExceptionStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPerformanceObligationExceptionStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        item.setStatus(BatchedPerformanceObligationExceptionStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPerformanceObligationExceptionStatus.PROPOSED), "move");
    }
}
