package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyContractForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyContractForecastRequiredCodeRule rule = new LegacyContractForecastRequiredCodeRule("legacy contract forecast needs a value");
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
