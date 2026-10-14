package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralBundleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FallbackDeferralBundleChannelLengthRule rule = new FallbackDeferralBundleChannelLengthRule(80);
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("x", "y");
        item.setChannel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
