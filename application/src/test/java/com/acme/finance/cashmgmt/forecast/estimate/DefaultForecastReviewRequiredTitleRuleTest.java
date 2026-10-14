package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultForecastReviewRequiredTitleRule rule = new DefaultForecastReviewRequiredTitleRule("default forecast review needs an entry");
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
