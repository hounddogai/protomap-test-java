package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        GlobalLeaseMilestoneCapacityRangeRule rule = new GlobalLeaseMilestoneCapacityRangeRule(16, 16);
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("x", "y");
        item.setCapacity(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
