package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleAllocationDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduleAllocationDiscountRangeRule rule = new ScheduleAllocationDiscountRangeRule(1.6, 196.8);
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("x", "y");
        item.setDiscount(198.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
