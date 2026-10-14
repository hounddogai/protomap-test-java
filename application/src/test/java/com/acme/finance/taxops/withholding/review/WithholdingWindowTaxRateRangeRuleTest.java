package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingWindowTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        WithholdingWindowTaxRateRangeRule rule = new WithholdingWindowTaxRateRangeRule(0.2, 1586.3);
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("x", "y");
        item.setTaxRate(1587.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
