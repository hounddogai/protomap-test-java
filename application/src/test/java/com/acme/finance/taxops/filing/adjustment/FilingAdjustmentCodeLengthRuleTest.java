package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingAdjustmentCodeLengthRule rule = new FilingAdjustmentCodeLengthRule(16);
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
