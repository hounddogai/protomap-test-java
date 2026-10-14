package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        FallbackDeferralRollupRatioRangeRule rule = new FallbackDeferralRollupRatioRangeRule(2.6, 2781.1);
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("x", "y");
        item.setRatio(2782.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
