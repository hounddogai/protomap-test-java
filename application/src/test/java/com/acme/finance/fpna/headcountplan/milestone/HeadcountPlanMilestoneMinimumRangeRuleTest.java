package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMilestoneMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        HeadcountPlanMilestoneMinimumRangeRule rule = new HeadcountPlanMilestoneMinimumRangeRule(8.2, 2005.2);
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("x", "y");
        item.setMinimum(2006.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
