package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ProvisionForecastRequiredTitleRule rule = new ProvisionForecastRequiredTitleRule("provision forecast needs a value");
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
