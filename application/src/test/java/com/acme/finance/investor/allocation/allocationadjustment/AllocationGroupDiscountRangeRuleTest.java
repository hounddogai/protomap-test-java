package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationGroupDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        AllocationGroupDiscountRangeRule rule = new AllocationGroupDiscountRangeRule(5.7, 1551.3);
        AllocationGroup item = AllocationGroups.newAllocationGroup("x", "y");
        item.setDiscount(1552.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
