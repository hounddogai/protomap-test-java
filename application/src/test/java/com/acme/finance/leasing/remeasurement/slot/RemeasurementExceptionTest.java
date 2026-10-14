package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementExceptionTest {
    @Test
    void startsInOpen() {
        RemeasurementException item = RemeasurementExceptions.newRemeasurementException("code-430", "name-976");
        assertEquals(RemeasurementExceptionStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        RemeasurementException item = RemeasurementExceptions.newRemeasurementException("code-430", "name-976");
        try {
            item.moveTo(RemeasurementExceptionStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementExceptionStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RemeasurementException item = RemeasurementExceptions.newRemeasurementException("code-430", "name-976");
        item.setStatus(RemeasurementExceptionStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementExceptionStatus.OPEN), "move");
    }
}
