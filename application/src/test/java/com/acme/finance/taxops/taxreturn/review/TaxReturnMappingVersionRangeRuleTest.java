package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMappingVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        TaxReturnMappingVersionRangeRule rule = new TaxReturnMappingVersionRangeRule(80, 120);
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("x", "y");
        item.setVersion(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
