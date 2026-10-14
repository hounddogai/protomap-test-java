package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryForecastItemRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryForecastItemRequiredEntityCodeRule rule = new PrimaryForecastItemRequiredEntityCodeRule("primary forecast item needs an entry");
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
