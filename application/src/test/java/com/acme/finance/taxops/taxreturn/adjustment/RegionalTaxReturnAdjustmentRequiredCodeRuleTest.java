package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalTaxReturnAdjustmentRequiredCodeRule rule = new RegionalTaxReturnAdjustmentRequiredCodeRule("regional tax return adjustment needs a value");
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
