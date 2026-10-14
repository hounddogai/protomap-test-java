package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationVarianceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AllocationVarianceRequiredTitleRule rule = new AllocationVarianceRequiredTitleRule("allocation variance needs a value");
        AllocationVariance item = AllocationVariances.newAllocationVariance("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
