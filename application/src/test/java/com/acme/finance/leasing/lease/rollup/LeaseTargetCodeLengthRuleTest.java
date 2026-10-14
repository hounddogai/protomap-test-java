package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseTargetCodeLengthRule rule = new LeaseTargetCodeLengthRule(86400);
        LeaseTarget item = LeaseTargets.newLeaseTarget("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
