package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveForecastBatchRequiredNameRule rule = new AdaptiveForecastBatchRequiredNameRule("adaptive forecast batch needs a value");
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
