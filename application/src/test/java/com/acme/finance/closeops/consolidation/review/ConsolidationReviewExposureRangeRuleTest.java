package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationReviewExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ConsolidationReviewExposureRangeRule rule = new ConsolidationReviewExposureRangeRule(8.4, 4603.9);
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("x", "y");
        item.setExposure(4605.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
