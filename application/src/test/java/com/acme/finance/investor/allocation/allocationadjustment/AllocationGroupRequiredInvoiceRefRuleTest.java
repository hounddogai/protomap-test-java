package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationGroupRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AllocationGroupRequiredInvoiceRefRule rule = new AllocationGroupRequiredInvoiceRefRule("allocation group needs this field");
        AllocationGroup item = AllocationGroups.newAllocationGroup("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
