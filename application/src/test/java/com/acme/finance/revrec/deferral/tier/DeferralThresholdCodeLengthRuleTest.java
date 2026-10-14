package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralThresholdCodeLengthRule rule = new DeferralThresholdCodeLengthRule(255);
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
