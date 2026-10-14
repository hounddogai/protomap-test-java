package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAllocationRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ProvisionAllocationRequiredRegionRule rule = new ProvisionAllocationRequiredRegionRule("provision allocation needs an entry");
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
