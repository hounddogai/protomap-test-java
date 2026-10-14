package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ForecastReviewRequiredLabelRule rule = new ForecastReviewRequiredLabelRule("forecast review needs this field");
        ForecastReview item = ForecastReviews.newForecastReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
