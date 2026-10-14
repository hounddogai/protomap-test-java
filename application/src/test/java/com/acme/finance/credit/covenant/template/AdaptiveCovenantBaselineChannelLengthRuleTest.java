package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        AdaptiveCovenantBaselineChannelLengthRule rule = new AdaptiveCovenantBaselineChannelLengthRule(86400);
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
