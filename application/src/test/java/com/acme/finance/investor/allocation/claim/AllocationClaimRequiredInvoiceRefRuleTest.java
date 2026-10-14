package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationClaimRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AllocationClaimRequiredInvoiceRefRule rule = new AllocationClaimRequiredInvoiceRefRule("allocation claim needs an entry");
        AllocationClaim item = AllocationClaims.newAllocationClaim("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
