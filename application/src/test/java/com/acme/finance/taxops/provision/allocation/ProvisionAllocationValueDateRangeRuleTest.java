package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAllocationValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ProvisionAllocationValueDateRangeRule rule = new ProvisionAllocationValueDateRangeRule(80, 255);
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
