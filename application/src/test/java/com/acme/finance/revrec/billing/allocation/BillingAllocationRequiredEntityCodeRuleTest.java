package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAllocationRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BillingAllocationRequiredEntityCodeRule rule = new BillingAllocationRequiredEntityCodeRule("billing allocation needs an entry");
        BillingAllocation item = BillingAllocations.newBillingAllocation("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
