package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FallbackDeferralOverrideDurationMinutesRangeRule rule = new FallbackDeferralOverrideDurationMinutesRangeRule(120, 3600);
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
