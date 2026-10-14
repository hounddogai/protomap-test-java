package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseMilestoneCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        GlobalRightOfUseMilestoneCapacityRangeRule rule = new GlobalRightOfUseMilestoneCapacityRangeRule(3600, 86400);
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
