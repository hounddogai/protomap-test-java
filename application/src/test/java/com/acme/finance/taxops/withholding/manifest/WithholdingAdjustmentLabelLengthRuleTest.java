package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WithholdingAdjustmentLabelLengthRule rule = new WithholdingAdjustmentLabelLengthRule(1000);
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
