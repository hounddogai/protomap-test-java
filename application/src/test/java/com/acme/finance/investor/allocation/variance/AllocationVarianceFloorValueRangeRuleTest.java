package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationVarianceFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        AllocationVarianceFloorValueRangeRule rule = new AllocationVarianceFloorValueRangeRule(0.1, 2940.1);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setFloorValue(2941.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
