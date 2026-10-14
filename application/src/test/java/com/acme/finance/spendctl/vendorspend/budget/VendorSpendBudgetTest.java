package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBudgetTest {
    @Test
    void startsInCreated() {
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("code-311", "label-957");
        assertEquals(VendorSpendBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("code-311", "label-957");
        try {
            item.moveTo(VendorSpendBudgetStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendBudgetStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("code-311", "label-957");
        item.setStatus(VendorSpendBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendBudgetStatus.CREATED), "move");
    }
}
