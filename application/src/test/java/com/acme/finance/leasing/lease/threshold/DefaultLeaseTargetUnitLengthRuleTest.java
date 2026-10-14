package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        DefaultLeaseTargetUnitLengthRule rule = new DefaultLeaseTargetUnitLengthRule(120);
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
