package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastRollupRequiredCodeRule rule = new ForecastRollupRequiredCodeRule("forecast rollup needs this field");
        ForecastRollup item = ForecastRollups.newForecastRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
