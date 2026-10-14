package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAdjustmentDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        FilingAdjustmentDiscountRangeRule rule = new FilingAdjustmentDiscountRangeRule(1.2, 2679.3);
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("x", "y");
        item.setDiscount(2680.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
