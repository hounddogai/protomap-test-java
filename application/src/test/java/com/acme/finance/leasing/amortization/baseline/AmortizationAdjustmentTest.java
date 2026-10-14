package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAdjustmentTest {
    @Test
    void startsInRequested() {
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("code-963", "label-345");
        assertEquals(AmortizationAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("code-963", "label-345");
        try {
            item.moveTo(AmortizationAdjustmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationAdjustmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("code-963", "label-345");
        item.setStatus(AmortizationAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationAdjustmentStatus.REQUESTED), "move");
    }
}
