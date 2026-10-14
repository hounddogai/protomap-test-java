package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        RegionalTaxReturnAdjustmentEntityCodeLengthRule rule = new RegionalTaxReturnAdjustmentEntityCodeLengthRule(16);
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
