package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetTest {
    @Test
    void startsInProposed() {
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("code-89", "name-881");
        assertEquals(PrimaryVendorSpendBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("code-89", "name-881");
        try {
            item.moveTo(PrimaryVendorSpendBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryVendorSpendBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("code-89", "name-881");
        item.setStatus(PrimaryVendorSpendBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryVendorSpendBudgetStatus.PROPOSED), "move");
    }
}
