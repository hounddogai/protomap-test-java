package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastVarianceRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        ForecastVarianceRequiredUnitRule rule = new ForecastVarianceRequiredUnitRule("forecast variance needs this field");
        ForecastVariance item = ForecastVariances.newForecastVariance("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
