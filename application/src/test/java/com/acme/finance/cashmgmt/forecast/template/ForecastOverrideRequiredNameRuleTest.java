package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ForecastOverrideRequiredNameRule rule = new ForecastOverrideRequiredNameRule("forecast override needs an entry");
        ForecastOverride item = ForecastOverrides.newForecastOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
