package com.acme.finance.spendctl.vendorspend.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendAllocationCodeLengthRule rule = new VendorSpendAllocationCodeLengthRule(1000);
        VendorSpendAllocation item = VendorSpendAllocations.newVendorSpendAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
