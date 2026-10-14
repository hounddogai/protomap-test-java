package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        HeadcountPlanAdjustmentCodeLengthRule rule = new HeadcountPlanAdjustmentCodeLengthRule(255);
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
