package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingThresholdRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingThresholdRequiredRegionRule rule = new FilingThresholdRequiredRegionRule("filing threshold needs a value");
        FilingThreshold item = FilingThresholds.newFilingThreshold("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
