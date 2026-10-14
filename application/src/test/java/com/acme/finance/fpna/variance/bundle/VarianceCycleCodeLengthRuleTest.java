package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceCycleCodeLengthRule rule = new VarianceCycleCodeLengthRule(1000);
        VarianceCycle item = VarianceCycles.newVarianceCycle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
