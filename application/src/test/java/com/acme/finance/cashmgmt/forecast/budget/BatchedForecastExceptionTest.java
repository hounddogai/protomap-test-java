package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedForecastExceptionTest {
    @Test
    void startsInRequested() {
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("code-784", "name-585");
        assertEquals(BatchedForecastExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("code-784", "name-585");
        try {
            item.moveTo(BatchedForecastExceptionStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedForecastExceptionStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("code-784", "name-585");
        item.setStatus(BatchedForecastExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedForecastExceptionStatus.REQUESTED), "move");
    }
}
