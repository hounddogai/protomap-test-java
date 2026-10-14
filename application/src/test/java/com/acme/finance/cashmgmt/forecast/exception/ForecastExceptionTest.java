package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastExceptionTest {
    @Test
    void startsInNew() {
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        assertEquals(ForecastExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        try {
            item.moveTo(ForecastExceptionStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastExceptionStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        item.setStatus(ForecastExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastExceptionStatus.NEW), "move");
    }
}
