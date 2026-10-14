package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationVarianceTest {
    @Test
    void startsInPlanned() {
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("code-955", "name-28");
        assertEquals(AmortizationVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("code-955", "name-28");
        try {
            item.moveTo(AmortizationVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("code-955", "name-28");
        item.setStatus(AmortizationVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationVarianceStatus.PLANNED), "move");
    }
}
