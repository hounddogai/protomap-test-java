package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAdjustmentStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        FilingAdjustmentStartsAtRangeRule rule = new FilingAdjustmentStartsAtRangeRule(120, 120);
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
