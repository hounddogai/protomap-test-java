package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralEstimateRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        DeferralEstimateRetriesRangeRule rule = new DeferralEstimateRetriesRangeRule(120, 1000);
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
