package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        DefaultForecastReviewRequiredExternalRefRule rule = new DefaultForecastReviewRequiredExternalRefRule("default forecast review needs a value");
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
