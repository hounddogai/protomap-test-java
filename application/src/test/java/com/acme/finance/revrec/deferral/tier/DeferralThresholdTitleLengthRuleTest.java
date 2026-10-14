package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralThresholdTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralThresholdTitleLengthRule rule = new DeferralThresholdTitleLengthRule(32);
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
