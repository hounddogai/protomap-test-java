package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotBaselineCodeLengthRule rule = new TaxLotBaselineCodeLengthRule(32);
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
