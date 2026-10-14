package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMilestoneMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        RightOfUseMilestoneMarginRangeRule rule = new RightOfUseMilestoneMarginRangeRule(1.1, 796.5);
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("x", "y");
        item.setMargin(798.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
