package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastGroupDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ForecastGroupDiscountRangeRule rule = new ForecastGroupDiscountRangeRule(3.3, 4889.4);
        ForecastGroup item = ForecastGroups.newForecastGroup("x", "y");
        item.setDiscount(4890.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
