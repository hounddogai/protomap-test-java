package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralAdjustmentTitleLengthRule rule = new DeferralAdjustmentTitleLengthRule(86400);
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
