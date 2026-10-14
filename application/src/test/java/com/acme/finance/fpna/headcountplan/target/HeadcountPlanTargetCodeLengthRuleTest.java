package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanTargetCodeLengthRule rule = new HeadcountPlanTargetCodeLengthRule(1000);
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
