package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineExceptionTest {
    @Test
    void startsInIdle() {
        CreditLineException item = CreditLineExceptions.newCreditLineException("code-3", "title-607");
        assertEquals(CreditLineExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CreditLineException item = CreditLineExceptions.newCreditLineException("code-3", "title-607");
        try {
            item.moveTo(CreditLineExceptionStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineExceptionStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CreditLineException item = CreditLineExceptions.newCreditLineException("code-3", "title-607");
        item.setStatus(CreditLineExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineExceptionStatus.IDLE), "move");
    }
}
