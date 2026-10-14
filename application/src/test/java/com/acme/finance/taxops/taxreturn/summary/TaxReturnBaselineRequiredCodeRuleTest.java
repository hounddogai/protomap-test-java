package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnBaselineRequiredCodeRule rule = new TaxReturnBaselineRequiredCodeRule("tax return baseline needs a value");
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
