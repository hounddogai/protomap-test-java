package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        AdaptiveForecastBatchRequiredFiscalPeriodRule rule = new AdaptiveForecastBatchRequiredFiscalPeriodRule("adaptive forecast batch needs an entry");
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
