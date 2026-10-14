package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PerformanceObligationTierRequiredReviewerRule rule = new PerformanceObligationTierRequiredReviewerRule("performance obligation tier needs this field");
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
