package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WithholdingMappingLabelLengthRule rule = new WithholdingMappingLabelLengthRule(80);
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
