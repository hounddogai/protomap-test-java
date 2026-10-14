package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastOverrideRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        ForecastOverrideRequiredGlAccountRule rule = new ForecastOverrideRequiredGlAccountRule("forecast override needs a value");
        ForecastOverride item = ForecastOverrides.newForecastOverride("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
