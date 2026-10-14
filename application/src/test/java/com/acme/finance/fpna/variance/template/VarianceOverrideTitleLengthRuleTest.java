package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceOverrideTitleLengthRule rule = new VarianceOverrideTitleLengthRule(120);
        VarianceOverride item = VarianceOverrides.newVarianceOverride("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
