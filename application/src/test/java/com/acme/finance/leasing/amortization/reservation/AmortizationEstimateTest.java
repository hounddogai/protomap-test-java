package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationEstimateTest {
    @Test
    void startsInRequested() {
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        assertEquals(AmortizationEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        try {
            item.moveTo(AmortizationEstimateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationEstimateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AmortizationEstimate item = AmortizationEstimates.newAmortizationEstimate("code-962", "label-755");
        item.setStatus(AmortizationEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationEstimateStatus.REQUESTED), "move");
    }
}
