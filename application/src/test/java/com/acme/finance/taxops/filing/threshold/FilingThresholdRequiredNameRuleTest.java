package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingThresholdRequiredNameRule rule = new FilingThresholdRequiredNameRule("filing threshold needs a value");
        FilingThreshold item = FilingThresholds.newFilingThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
