package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotVarianceCodeLengthRule rule = new TaxLotVarianceCodeLengthRule(1000);
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
