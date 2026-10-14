package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ForecastQuotaRequiredTitleRule rule = new ForecastQuotaRequiredTitleRule("forecast quota needs an entry");
        ForecastQuota item = ForecastQuotas.newForecastQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
