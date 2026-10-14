package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackDeferralOverrideNameLengthRule rule = new FallbackDeferralOverrideNameLengthRule(86400);
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
