package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBaselineQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingBaselineQuantityRangeRule rule = new FilingBaselineQuantityRangeRule(120, 1000);
        FilingBaseline item = FilingBaselines.newFilingBaseline("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
