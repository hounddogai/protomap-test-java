package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        HeadcountPlanOverrideNameLengthRule rule = new HeadcountPlanOverrideNameLengthRule(64);
        HeadcountPlanOverride item = HeadcountPlanOverrides.newHeadcountPlanOverride("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
