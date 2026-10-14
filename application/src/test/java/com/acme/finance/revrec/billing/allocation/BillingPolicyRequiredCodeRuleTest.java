package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingPolicyRequiredCodeRule rule = new BillingPolicyRequiredCodeRule("billing policy needs this field");
        BillingPolicy item = BillingPolicies.newBillingPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
