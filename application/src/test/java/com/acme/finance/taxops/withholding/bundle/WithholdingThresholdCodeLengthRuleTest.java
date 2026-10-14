package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingThresholdCodeLengthRule rule = new WithholdingThresholdCodeLengthRule(120);
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
