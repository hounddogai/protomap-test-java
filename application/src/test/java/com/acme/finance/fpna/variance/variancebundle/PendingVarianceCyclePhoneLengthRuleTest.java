package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingVarianceCyclePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PendingVarianceCyclePhoneLengthRule rule = new PendingVarianceCyclePhoneLengthRule(86400);
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
