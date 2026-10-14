package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        HeadcountPlanThresholdRequiredChannelRule rule = new HeadcountPlanThresholdRequiredChannelRule("headcount plan threshold needs an entry");
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
