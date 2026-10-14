package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachExceptionCodeLengthRule rule = new PolicyBreachExceptionCodeLengthRule(1000);
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
