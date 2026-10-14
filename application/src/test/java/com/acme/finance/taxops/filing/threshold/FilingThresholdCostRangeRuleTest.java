package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingThresholdCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        FilingThresholdCostRangeRule rule = new FilingThresholdCostRangeRule(3.8, 4306.6);
        FilingThreshold item = FilingThresholds.newFilingThreshold("x", "y");
        item.setCost(4308.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
