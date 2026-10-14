package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationOverrideRequiredCodeRule rule = new AllocationOverrideRequiredCodeRule("allocation override needs a value");
        AllocationOverride item = AllocationOverrides.newAllocationOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
