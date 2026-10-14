package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        FallbackDeferralRollupVersionRangeRule rule = new FallbackDeferralRollupVersionRangeRule(1000, 1000);
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
