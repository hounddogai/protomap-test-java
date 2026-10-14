package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        StrictCovenantThresholdChannelLengthRule rule = new StrictCovenantThresholdChannelLengthRule(64);
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
