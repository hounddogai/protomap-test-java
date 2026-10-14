package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingVarianceCycleCodeLengthRule rule = new PendingVarianceCycleCodeLengthRule(86400);
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
