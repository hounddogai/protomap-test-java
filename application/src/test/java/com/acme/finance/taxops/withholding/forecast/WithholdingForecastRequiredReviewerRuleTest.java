package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingForecastRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        WithholdingForecastRequiredReviewerRule rule = new WithholdingForecastRequiredReviewerRule("withholding forecast needs a value");
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
