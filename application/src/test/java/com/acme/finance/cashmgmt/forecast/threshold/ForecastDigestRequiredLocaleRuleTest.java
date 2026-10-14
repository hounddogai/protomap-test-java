package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDigestRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ForecastDigestRequiredLocaleRule rule = new ForecastDigestRequiredLocaleRule("forecast digest needs a value");
        ForecastDigest item = ForecastDigests.newForecastDigest("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
