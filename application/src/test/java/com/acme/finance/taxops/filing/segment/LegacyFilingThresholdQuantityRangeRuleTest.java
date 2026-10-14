package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyFilingThresholdQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LegacyFilingThresholdQuantityRangeRule rule = new LegacyFilingThresholdQuantityRangeRule(16, 255);
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
