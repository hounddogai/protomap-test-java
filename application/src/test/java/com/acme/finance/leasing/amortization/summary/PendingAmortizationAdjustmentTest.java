package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAmortizationAdjustmentTest {
    @Test
    void startsInPlanned() {
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("code-891", "title-783");
        assertEquals(PendingAmortizationAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("code-891", "title-783");
        try {
            item.moveTo(PendingAmortizationAdjustmentStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAmortizationAdjustmentStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("code-891", "title-783");
        item.setStatus(PendingAmortizationAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAmortizationAdjustmentStatus.PLANNED), "move");
    }
}
