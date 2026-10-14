package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastDraftMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        StrictForecastDraftMinimumRangeRule rule = new StrictForecastDraftMinimumRangeRule(8.1, 3775.8);
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("x", "y");
        item.setMinimum(3777.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
