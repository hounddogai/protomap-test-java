package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastGroupChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ForecastGroupChecksumLengthRule rule = new ForecastGroupChecksumLengthRule(64);
        ForecastGroup item = ForecastGroups.newForecastGroup("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
