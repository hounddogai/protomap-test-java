package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingAllocationCodeLengthRule rule = new BillingAllocationCodeLengthRule(120);
        BillingAllocation item = BillingAllocations.newBillingAllocation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
