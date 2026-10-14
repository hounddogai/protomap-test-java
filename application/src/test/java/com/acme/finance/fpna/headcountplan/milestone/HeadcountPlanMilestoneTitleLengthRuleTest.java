package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanMilestoneTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        HeadcountPlanMilestoneTitleLengthRule rule = new HeadcountPlanMilestoneTitleLengthRule(16);
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
