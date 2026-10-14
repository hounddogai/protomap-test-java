package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        FallbackDeferralOverrideEntityCodeLengthRule rule = new FallbackDeferralOverrideEntityCodeLengthRule(16);
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
