package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastDigestCodeLengthRule rule = new ForecastDigestCodeLengthRule(1000);
        ForecastDigest item = ForecastDigests.newForecastDigest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
