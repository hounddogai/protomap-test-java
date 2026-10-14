package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxLotRollupLabelLengthRule rule = new TaxLotRollupLabelLengthRule(255);
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
