package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralThresholdEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        DeferralThresholdEntityCodeLengthRule rule = new DeferralThresholdEntityCodeLengthRule(64);
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
