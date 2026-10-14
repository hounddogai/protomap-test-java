package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationExceptionTest {
    @Test
    void startsInNew() {
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        assertEquals(AmortizationExceptionStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        try {
            item.moveTo(AmortizationExceptionStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationExceptionStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AmortizationException item = AmortizationExceptions.newAmortizationException("code-540", "label-763");
        item.setStatus(AmortizationExceptionStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationExceptionStatus.NEW), "move");
    }
}
