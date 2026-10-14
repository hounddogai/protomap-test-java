package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAllocationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ProvisionAllocationRequiredTitleRule rule = new ProvisionAllocationRequiredTitleRule("provision allocation needs a value");
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
