package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        HeadcountPlanThresholdChannelLengthRule rule = new HeadcountPlanThresholdChannelLengthRule(80);
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("x", "y");
        item.setChannel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
