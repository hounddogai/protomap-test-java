package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionForecastReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        CashPositionForecastReviewerLengthRule rule = new CashPositionForecastReviewerLengthRule(3600);
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
