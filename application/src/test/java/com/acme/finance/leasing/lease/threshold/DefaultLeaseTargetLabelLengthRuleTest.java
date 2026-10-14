package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultLeaseTargetLabelLengthRule rule = new DefaultLeaseTargetLabelLengthRule(1000);
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
