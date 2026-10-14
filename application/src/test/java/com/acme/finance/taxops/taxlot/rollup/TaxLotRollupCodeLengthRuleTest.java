package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotRollupCodeLengthRule rule = new TaxLotRollupCodeLengthRule(1000);
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
