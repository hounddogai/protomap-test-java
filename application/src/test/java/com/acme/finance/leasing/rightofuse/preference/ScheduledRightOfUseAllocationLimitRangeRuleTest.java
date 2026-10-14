package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledRightOfUseAllocationLimitRangeRule rule = new ScheduledRightOfUseAllocationLimitRangeRule(32, 1000);
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
