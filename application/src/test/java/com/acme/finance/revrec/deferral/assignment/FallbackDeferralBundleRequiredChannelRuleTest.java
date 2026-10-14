package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralBundleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        FallbackDeferralBundleRequiredChannelRule rule = new FallbackDeferralBundleRequiredChannelRule("fallback deferral bundle needs this field");
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
