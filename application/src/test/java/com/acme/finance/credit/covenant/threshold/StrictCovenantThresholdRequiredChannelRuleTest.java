package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        StrictCovenantThresholdRequiredChannelRule rule = new StrictCovenantThresholdRequiredChannelRule("strict covenant threshold needs a value");
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
