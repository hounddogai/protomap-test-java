package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualPolicyCodeLengthRule rule = new AccrualPolicyCodeLengthRule(120);
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
