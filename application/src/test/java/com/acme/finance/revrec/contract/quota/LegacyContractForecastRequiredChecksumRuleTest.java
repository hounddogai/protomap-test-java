package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyContractForecastRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LegacyContractForecastRequiredChecksumRule rule = new LegacyContractForecastRequiredChecksumRule("legacy contract forecast needs this field");
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
