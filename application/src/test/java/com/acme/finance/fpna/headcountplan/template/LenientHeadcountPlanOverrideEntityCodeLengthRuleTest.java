package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        LenientHeadcountPlanOverrideEntityCodeLengthRule rule = new LenientHeadcountPlanOverrideEntityCodeLengthRule(1000);
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("x", "y");
        item.setEntityCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
