package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualPolicyRequiredCodeRule rule = new AccrualPolicyRequiredCodeRule("accrual policy needs a value");
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
