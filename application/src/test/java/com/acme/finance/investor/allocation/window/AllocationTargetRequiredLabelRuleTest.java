package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationTargetRequiredLabelRule rule = new AllocationTargetRequiredLabelRule("allocation target needs an entry");
        AllocationTarget item = AllocationTargets.newAllocationTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
