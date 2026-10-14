package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackDeferralOverrideCodeLengthRule rule = new FallbackDeferralOverrideCodeLengthRule(1000);
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
