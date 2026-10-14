package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMappingTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        WithholdingMappingTaxRateRangeRule rule = new WithholdingMappingTaxRateRangeRule(8.6, 1980.0);
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("x", "y");
        item.setTaxRate(1981.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
