package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingAllocationRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        BillingAllocationRequiredCountryRule rule = new BillingAllocationRequiredCountryRule("billing allocation needs this field");
        BillingAllocation item = BillingAllocations.newBillingAllocation("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
