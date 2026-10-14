package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingHeadcountPlanOverrideRequiredTitleRule rule = new RollingHeadcountPlanOverrideRequiredTitleRule("rolling headcount plan override needs a value");
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
