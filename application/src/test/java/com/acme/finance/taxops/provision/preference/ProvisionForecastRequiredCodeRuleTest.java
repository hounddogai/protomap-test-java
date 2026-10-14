package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionForecastRequiredCodeRule rule = new ProvisionForecastRequiredCodeRule("provision forecast needs a value");
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
