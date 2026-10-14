package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackDeferralRollupCodeLengthRule rule = new FallbackDeferralRollupCodeLengthRule(120);
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
