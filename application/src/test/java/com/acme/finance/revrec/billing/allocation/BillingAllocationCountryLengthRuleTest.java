package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        BillingAllocationCountryLengthRule rule = new BillingAllocationCountryLengthRule(16);
        BillingAllocation item = BillingAllocations.newBillingAllocation("x", "y");
        item.setCountry("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
