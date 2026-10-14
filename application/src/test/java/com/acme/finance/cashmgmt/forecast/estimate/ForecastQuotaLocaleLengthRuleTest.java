package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastQuotaLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ForecastQuotaLocaleLengthRule rule = new ForecastQuotaLocaleLengthRule(80);
        ForecastQuota item = ForecastQuotas.newForecastQuota("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
