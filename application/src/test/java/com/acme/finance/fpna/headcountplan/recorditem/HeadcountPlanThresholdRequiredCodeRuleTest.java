package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanThresholdRequiredCodeRule rule = new HeadcountPlanThresholdRequiredCodeRule("headcount plan threshold needs an entry");
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
