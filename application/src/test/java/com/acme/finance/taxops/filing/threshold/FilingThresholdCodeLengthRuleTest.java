package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingThresholdCodeLengthRule rule = new FilingThresholdCodeLengthRule(80);
        FilingThreshold item = FilingThresholds.newFilingThreshold("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
