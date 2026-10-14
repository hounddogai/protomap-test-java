package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyFilingThresholdRequiredCodeRule rule = new LegacyFilingThresholdRequiredCodeRule("legacy filing threshold needs an entry");
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
