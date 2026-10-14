package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyContractForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyContractForecastRequiredTitleRule rule = new LegacyContractForecastRequiredTitleRule("legacy contract forecast needs a value");
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
