package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingRuleCodeLengthRule rule = new BillingRuleCodeLengthRule(80);
        BillingRule item = BillingRules.newBillingRule("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
