package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanOverrideRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        HeadcountPlanOverrideRequiredGlAccountRule rule = new HeadcountPlanOverrideRequiredGlAccountRule("headcount plan override needs this field");
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
