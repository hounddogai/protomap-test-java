package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        LegacyFilingThresholdCountryLengthRule rule = new LegacyFilingThresholdCountryLengthRule(120);
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("x", "y");
        item.setCountry("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
