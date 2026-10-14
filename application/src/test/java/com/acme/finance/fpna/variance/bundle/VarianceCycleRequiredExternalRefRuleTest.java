package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceCycleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        VarianceCycleRequiredExternalRefRule rule = new VarianceCycleRequiredExternalRefRule("variance cycle needs an entry");
        VarianceCycle item = VarianceCycles.newVarianceCycle("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
