package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BillingPolicyLabelLengthRule rule = new BillingPolicyLabelLengthRule(1000);
        BillingPolicy item = BillingPolicies.newBillingPolicy("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
