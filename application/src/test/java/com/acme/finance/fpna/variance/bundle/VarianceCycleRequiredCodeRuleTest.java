package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceCycleRequiredCodeRule rule = new VarianceCycleRequiredCodeRule("variance cycle needs an entry");
        VarianceCycle item = VarianceCycles.newVarianceCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
