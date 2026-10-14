package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPeriodCloseAllocationRequiredCodeRule rule = new WeightedPeriodCloseAllocationRequiredCodeRule("weighted period close allocation needs an entry");
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
