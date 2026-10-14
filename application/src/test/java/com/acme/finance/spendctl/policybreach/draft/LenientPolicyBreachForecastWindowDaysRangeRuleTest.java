package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachForecastWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        LenientPolicyBreachForecastWindowDaysRangeRule rule = new LenientPolicyBreachForecastWindowDaysRangeRule(64, 255);
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
