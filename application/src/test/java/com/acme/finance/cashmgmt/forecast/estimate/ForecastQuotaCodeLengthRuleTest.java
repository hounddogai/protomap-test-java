package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastQuotaCodeLengthRule rule = new ForecastQuotaCodeLengthRule(1000);
        ForecastQuota item = ForecastQuotas.newForecastQuota("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
