package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualForecastDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualForecastDigestCodeLengthRule rule = new ManualForecastDigestCodeLengthRule(80);
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
