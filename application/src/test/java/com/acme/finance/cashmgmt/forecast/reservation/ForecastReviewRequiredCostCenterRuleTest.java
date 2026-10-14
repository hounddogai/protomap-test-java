package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastReviewRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ForecastReviewRequiredCostCenterRule rule = new ForecastReviewRequiredCostCenterRule("forecast review needs this field");
        ForecastReview item = ForecastReviews.newForecastReview("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
