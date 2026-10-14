package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DeferralEstimateRequiredTitleRule rule = new DeferralEstimateRequiredTitleRule("deferral estimate needs this field");
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
