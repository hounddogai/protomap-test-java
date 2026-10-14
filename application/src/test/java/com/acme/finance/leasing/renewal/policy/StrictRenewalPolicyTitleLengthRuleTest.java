package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictRenewalPolicyTitleLengthRule rule = new StrictRenewalPolicyTitleLengthRule(64);
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
