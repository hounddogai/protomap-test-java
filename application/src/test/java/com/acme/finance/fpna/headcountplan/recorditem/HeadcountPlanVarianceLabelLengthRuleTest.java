package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanVarianceLabelLengthRule rule = new HeadcountPlanVarianceLabelLengthRule(120);
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
