package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LeaseTierLabelLengthRule rule = new LeaseTierLabelLengthRule(255);
        LeaseTier item = LeaseTiers.newLeaseTier("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
