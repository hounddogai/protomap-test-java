package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralBundleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        FallbackDeferralBundleEndsAtRangeRule rule = new FallbackDeferralBundleEndsAtRangeRule(64, 3600);
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
