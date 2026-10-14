package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BillingRollupCodeLengthRule rule = new BillingRollupCodeLengthRule(255);
        BillingRollup item = BillingRollups.newBillingRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
