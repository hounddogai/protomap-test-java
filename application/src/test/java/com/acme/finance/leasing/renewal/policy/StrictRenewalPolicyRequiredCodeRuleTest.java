package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictRenewalPolicyRequiredCodeRule rule = new StrictRenewalPolicyRequiredCodeRule("strict renewal policy needs an entry");
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
