package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMilestoneGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RightOfUseMilestoneGraceDaysRangeRule rule = new RightOfUseMilestoneGraceDaysRangeRule(1000, 3600);
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
