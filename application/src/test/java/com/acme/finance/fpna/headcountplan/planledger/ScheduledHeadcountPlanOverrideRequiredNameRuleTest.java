package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledHeadcountPlanOverrideRequiredNameRule rule = new ScheduledHeadcountPlanOverrideRequiredNameRule("scheduled headcount plan override needs a value");
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
