package com.acme.finance.spendctl.vendorspend.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAllocationExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        VendorSpendAllocationExpiresAtRangeRule rule = new VendorSpendAllocationExpiresAtRangeRule(16, 80);
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
