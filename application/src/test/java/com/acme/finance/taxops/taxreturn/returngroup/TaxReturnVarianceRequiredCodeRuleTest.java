package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnVarianceRequiredCodeRule rule = new TaxReturnVarianceRequiredCodeRule("tax return variance needs a value");
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
