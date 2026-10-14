package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationAdjustmentTest {
    @Test
    void startsInCreated() {
        LegacyAmortizationAdjustment item = LegacyAmortizationAdjustments.newLegacyAmortizationAdjustment("code-113", "label-478");
        assertEquals(LegacyAmortizationAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyAmortizationAdjustment item = LegacyAmortizationAdjustments.newLegacyAmortizationAdjustment("code-113", "label-478");
        try {
            item.moveTo(LegacyAmortizationAdjustmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAmortizationAdjustmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyAmortizationAdjustment item = LegacyAmortizationAdjustments.newLegacyAmortizationAdjustment("code-113", "label-478");
        item.setStatus(LegacyAmortizationAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAmortizationAdjustmentStatus.CREATED), "move");
    }
}
