package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        WeightedTaxReturnForecastRequiredReviewerRule rule = new WeightedTaxReturnForecastRequiredReviewerRule("weighted tax return forecast needs a value");
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
