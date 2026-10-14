package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDigestPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ForecastDigestPhoneLengthRule rule = new ForecastDigestPhoneLengthRule(86400);
        ForecastDigest item = ForecastDigests.newForecastDigest("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
