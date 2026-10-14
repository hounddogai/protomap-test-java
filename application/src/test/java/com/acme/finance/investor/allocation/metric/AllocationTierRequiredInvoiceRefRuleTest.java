package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTierRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AllocationTierRequiredInvoiceRefRule rule = new AllocationTierRequiredInvoiceRefRule("allocation tier needs this field");
        AllocationTier item = AllocationTiers.newAllocationTier("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
