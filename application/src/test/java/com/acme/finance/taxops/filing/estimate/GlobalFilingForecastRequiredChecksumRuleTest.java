package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingForecastRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        GlobalFilingForecastRequiredChecksumRule rule = new GlobalFilingForecastRequiredChecksumRule("global filing forecast needs a value");
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
