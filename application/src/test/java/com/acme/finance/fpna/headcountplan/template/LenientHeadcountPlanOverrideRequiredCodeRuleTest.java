package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientHeadcountPlanOverrideRequiredCodeRule rule = new LenientHeadcountPlanOverrideRequiredCodeRule("lenient headcount plan override needs this field");
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
