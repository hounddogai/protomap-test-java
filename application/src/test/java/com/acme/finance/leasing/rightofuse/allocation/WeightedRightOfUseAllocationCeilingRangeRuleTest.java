package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseAllocationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        WeightedRightOfUseAllocationCeilingRangeRule rule = new WeightedRightOfUseAllocationCeilingRangeRule(1.8, 1839.7);
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("x", "y");
        item.setCeiling(1841.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
