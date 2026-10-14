package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachExceptionRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PolicyBreachExceptionRequiredLabelRule rule = new PolicyBreachExceptionRequiredLabelRule("policy breach exception needs a value");
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
