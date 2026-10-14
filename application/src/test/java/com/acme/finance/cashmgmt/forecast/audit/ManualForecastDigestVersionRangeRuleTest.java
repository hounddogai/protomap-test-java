package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualForecastDigestVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ManualForecastDigestVersionRangeRule rule = new ManualForecastDigestVersionRangeRule(16, 80);
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
