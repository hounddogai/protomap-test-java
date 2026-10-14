package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseExceptionTest {
    @Test
    void startsInNew() {
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        assertEquals(LeaseExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        try {
            item.moveTo(LeaseExceptionStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseExceptionStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        item.setStatus(LeaseExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseExceptionStatus.NEW), "move");
    }
}
