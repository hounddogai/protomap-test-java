package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingBudgetTest {
    @Test
    void startsInIdle() {
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        assertEquals(RegionalBillingBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        try {
            item.moveTo(RegionalBillingBudgetStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBillingBudgetStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        item.setStatus(RegionalBillingBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBillingBudgetStatus.IDLE), "move");
    }
}
