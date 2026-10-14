package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxReturnAdjustmentRequiredLabelRule rule = new TaxReturnAdjustmentRequiredLabelRule("tax return adjustment needs this field");
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
