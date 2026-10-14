package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingVarianceCycleRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PendingVarianceCycleRequiredPhoneRule rule = new PendingVarianceCycleRequiredPhoneRule("pending variance cycle needs this field");
        PendingVarianceCycle item = PendingVarianceCycles.newPendingVarianceCycle("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
