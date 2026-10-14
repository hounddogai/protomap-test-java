package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledHeadcountPlanOverrideRequiredLabelRule rule = new ScheduledHeadcountPlanOverrideRequiredLabelRule("scheduled headcount plan override needs a value");
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
