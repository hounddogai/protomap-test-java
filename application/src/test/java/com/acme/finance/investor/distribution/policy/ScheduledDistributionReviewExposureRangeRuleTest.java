package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ScheduledDistributionReviewExposureRangeRule rule = new ScheduledDistributionReviewExposureRangeRule(9.5, 352.7);
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("x", "y");
        item.setExposure(354.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
