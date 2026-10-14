package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationBudgetTest {
    @Test
    void startsInIdle() {
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("code-370", "title-490");
        assertEquals(LegacyAmortizationBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("code-370", "title-490");
        try {
            item.moveTo(LegacyAmortizationBudgetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAmortizationBudgetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("code-370", "title-490");
        item.setStatus(LegacyAmortizationBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAmortizationBudgetStatus.IDLE), "move");
    }
}
