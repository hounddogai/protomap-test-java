package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        WeightedRightOfUseAllocationRequiredSourceRule rule = new WeightedRightOfUseAllocationRequiredSourceRule("weighted right of use allocation needs this field");
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
