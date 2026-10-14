package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralEstimateTitleLengthRule rule = new DeferralEstimateTitleLengthRule(255);
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
