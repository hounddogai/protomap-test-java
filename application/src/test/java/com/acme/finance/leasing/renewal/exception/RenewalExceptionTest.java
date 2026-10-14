package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalExceptionTest {
    @Test
    void startsInIdle() {
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        assertEquals(RenewalExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        try {
            item.moveTo(RenewalExceptionStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalExceptionStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        item.setStatus(RenewalExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalExceptionStatus.IDLE), "move");
    }
}
