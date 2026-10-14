package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalForecastGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalForecastGroupCodeLengthRule rule = new RegionalForecastGroupCodeLengthRule(120);
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
