package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralEstimateRequiredCodeRule rule = new DeferralEstimateRequiredCodeRule("deferral estimate needs an entry");
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
