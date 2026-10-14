package com.acme.finance.revrec.deferral.deferralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralEstimateEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        AdaptiveDeferralEstimateEndsAtRangeRule rule = new AdaptiveDeferralEstimateEndsAtRangeRule(64, 80);
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
