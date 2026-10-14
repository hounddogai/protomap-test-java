package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationExceptionTest {
    @Test
    void startsInProposed() {
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("code-126", "name-164");
        assertEquals(WeightedAmortizationExceptionStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("code-126", "name-164");
        try {
            item.moveTo(WeightedAmortizationExceptionStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAmortizationExceptionStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedAmortizationException item = WeightedAmortizationExceptions.newWeightedAmortizationException("code-126", "name-164");
        item.setStatus(WeightedAmortizationExceptionStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAmortizationExceptionStatus.PROPOSED), "move");
    }
}
