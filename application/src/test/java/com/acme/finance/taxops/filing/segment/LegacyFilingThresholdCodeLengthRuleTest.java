package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyFilingThresholdCodeLengthRule rule = new LegacyFilingThresholdCodeLengthRule(255);
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
