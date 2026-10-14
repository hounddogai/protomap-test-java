package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastOverridePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ForecastOverridePrincipalRangeRule rule = new ForecastOverridePrincipalRangeRule(6.9, 1941.6);
        ForecastOverride item = ForecastOverrides.newForecastOverride("x", "y");
        item.setPrincipal(1943.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
