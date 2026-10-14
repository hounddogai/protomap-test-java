package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotVarianceRequiredCodeRule rule = new TaxLotVarianceRequiredCodeRule("tax lot variance needs this field");
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
