package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanMilestoneCodeLengthRule rule = new HeadcountPlanMilestoneCodeLengthRule(80);
        HeadcountPlanMilestone item = HeadcountPlanMilestones.newHeadcountPlanMilestone("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
