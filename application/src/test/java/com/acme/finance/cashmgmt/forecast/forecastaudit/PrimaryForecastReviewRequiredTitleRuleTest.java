package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryForecastReviewRequiredTitleRule rule = new PrimaryForecastReviewRequiredTitleRule("primary forecast review needs an entry");
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
