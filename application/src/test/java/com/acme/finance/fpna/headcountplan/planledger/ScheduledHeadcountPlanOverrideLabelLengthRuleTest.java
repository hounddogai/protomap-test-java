package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledHeadcountPlanOverrideLabelLengthRule rule = new ScheduledHeadcountPlanOverrideLabelLengthRule(80);
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
