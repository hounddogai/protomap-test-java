package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxReturnAdjustmentNameLengthRule rule = new TaxReturnAdjustmentNameLengthRule(80);
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
