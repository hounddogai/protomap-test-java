package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyContractForecastChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LegacyContractForecastChecksumLengthRule rule = new LegacyContractForecastChecksumLengthRule(80);
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
