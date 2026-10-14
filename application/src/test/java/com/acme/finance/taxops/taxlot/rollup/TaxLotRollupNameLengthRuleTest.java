package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotRollupNameLengthRule rule = new TaxLotRollupNameLengthRule(16);
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
