package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingExceptionTest {
    @Test
    void startsInIdle() {
        WithholdingException item = WithholdingExceptions.newWithholdingException("code-849", "label-577");
        assertEquals(WithholdingExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        WithholdingException item = WithholdingExceptions.newWithholdingException("code-849", "label-577");
        try {
            item.moveTo(WithholdingExceptionStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingExceptionStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WithholdingException item = WithholdingExceptions.newWithholdingException("code-849", "label-577");
        item.setStatus(WithholdingExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingExceptionStatus.IDLE), "move");
    }
}
