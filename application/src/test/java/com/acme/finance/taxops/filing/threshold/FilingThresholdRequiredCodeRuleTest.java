package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingThresholdRequiredCodeRule rule = new FilingThresholdRequiredCodeRule("filing threshold needs this field");
        FilingThreshold item = FilingThresholds.newFilingThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
