package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        HeadcountPlanVarianceRequiredLabelRule rule = new HeadcountPlanVarianceRequiredLabelRule("headcount plan variance needs a value");
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
