package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLeaseTargetGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        DefaultLeaseTargetGlAccountLengthRule rule = new DefaultLeaseTargetGlAccountLengthRule(16);
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
