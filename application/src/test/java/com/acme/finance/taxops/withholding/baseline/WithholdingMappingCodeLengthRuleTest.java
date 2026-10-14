package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingMappingCodeLengthRule rule = new WithholdingMappingCodeLengthRule(16);
        WithholdingMapping item = WithholdingMappings.newWithholdingMapping("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
