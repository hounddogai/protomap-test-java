package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScheduledRightOfUseAllocationGraceDaysRangeRule rule = new ScheduledRightOfUseAllocationGraceDaysRangeRule(120, 1000);
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
