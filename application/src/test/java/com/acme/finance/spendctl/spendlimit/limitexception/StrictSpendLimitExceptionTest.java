package com.acme.finance.spendctl.spendlimit.limitexception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSpendLimitExceptionTest {
    @Test
    void startsInNew() {
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("code-804", "label-780");
        assertEquals(StrictSpendLimitExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("code-804", "label-780");
        try {
            item.moveTo(StrictSpendLimitExceptionStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSpendLimitExceptionStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("code-804", "label-780");
        item.setStatus(StrictSpendLimitExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSpendLimitExceptionStatus.NEW), "move");
    }
}
