package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralBundleDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FallbackDeferralBundleDurationMinutesRangeRule rule = new FallbackDeferralBundleDurationMinutesRangeRule(120, 3600);
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
