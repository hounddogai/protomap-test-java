package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceOverrideCodeLengthRule rule = new VarianceOverrideCodeLengthRule(16);
        VarianceOverride item = VarianceOverrides.newVarianceOverride("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
