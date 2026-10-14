package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationTargetRequiredNameRule rule = new AllocationTargetRequiredNameRule("allocation target needs an entry");
        AllocationTarget item = AllocationTargets.newAllocationTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
