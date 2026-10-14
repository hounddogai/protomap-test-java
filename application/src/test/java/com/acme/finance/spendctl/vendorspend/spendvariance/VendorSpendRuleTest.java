package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendRuleTest {
    @Test
    void startsInPlanned() {
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("code-268", "name-50");
        assertEquals(VendorSpendRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("code-268", "name-50");
        try {
            item.moveTo(VendorSpendRuleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendRuleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("code-268", "name-50");
        item.setStatus(VendorSpendRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendRuleStatus.PLANNED), "move");
    }
}
