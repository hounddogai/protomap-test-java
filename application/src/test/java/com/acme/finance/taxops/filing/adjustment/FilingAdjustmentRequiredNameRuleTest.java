package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingAdjustmentRequiredNameRule rule = new FilingAdjustmentRequiredNameRule("filing adjustment needs this field");
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
