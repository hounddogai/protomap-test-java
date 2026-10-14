package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationTargetRequiredCodeRule rule = new AllocationTargetRequiredCodeRule("allocation target needs an entry");
        AllocationTarget item = AllocationTargets.newAllocationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
