package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalTaxReturnAdjustmentRequiredTitleRule rule = new RegionalTaxReturnAdjustmentRequiredTitleRule("regional tax return adjustment needs a value");
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
