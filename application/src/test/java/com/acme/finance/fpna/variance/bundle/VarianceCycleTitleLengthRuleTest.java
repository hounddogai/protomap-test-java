package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceCycleTitleLengthRule rule = new VarianceCycleTitleLengthRule(32);
        VarianceCycle item = VarianceCycles.newVarianceCycle("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
