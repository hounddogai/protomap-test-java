package com.acme.finance.fpna.driver.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverExceptionTest {
    @Test
    void startsInPlanned() {
        DriverException item = DriverExceptions.newDriverException("code-421", "name-526");
        assertEquals(DriverExceptionStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        DriverException item = DriverExceptions.newDriverException("code-421", "name-526");
        try {
            item.moveTo(DriverExceptionStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverExceptionStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DriverException item = DriverExceptions.newDriverException("code-421", "name-526");
        item.setStatus(DriverExceptionStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverExceptionStatus.PLANNED), "move");
    }
}
