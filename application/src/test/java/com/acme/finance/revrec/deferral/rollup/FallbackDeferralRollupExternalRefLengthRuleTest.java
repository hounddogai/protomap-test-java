package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        FallbackDeferralRollupExternalRefLengthRule rule = new FallbackDeferralRollupExternalRefLengthRule(86400);
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
