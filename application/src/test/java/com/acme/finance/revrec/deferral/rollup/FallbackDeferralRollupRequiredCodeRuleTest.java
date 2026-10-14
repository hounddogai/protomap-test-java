package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackDeferralRollupRequiredCodeRule rule = new FallbackDeferralRollupRequiredCodeRule("fallback deferral rollup needs an entry");
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
