package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledHeadcountPlanOverrideCodeLengthRule rule = new ScheduledHeadcountPlanOverrideCodeLengthRule(120);
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
