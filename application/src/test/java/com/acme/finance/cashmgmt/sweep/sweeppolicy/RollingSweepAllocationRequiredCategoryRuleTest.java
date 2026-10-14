package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepAllocationRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RollingSweepAllocationRequiredCategoryRule rule = new RollingSweepAllocationRequiredCategoryRule("rolling sweep allocation needs a value");
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
