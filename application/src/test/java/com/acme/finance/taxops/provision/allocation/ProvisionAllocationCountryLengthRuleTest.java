package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ProvisionAllocationCountryLengthRule rule = new ProvisionAllocationCountryLengthRule(1000);
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
