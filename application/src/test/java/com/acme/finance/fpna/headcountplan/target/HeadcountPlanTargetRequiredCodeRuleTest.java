package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanTargetRequiredCodeRule rule = new HeadcountPlanTargetRequiredCodeRule("headcount plan target needs this field");
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
