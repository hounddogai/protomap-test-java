package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        HeadcountPlanVarianceSourceLengthRule rule = new HeadcountPlanVarianceSourceLengthRule(255);
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
