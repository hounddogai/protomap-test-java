package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalPolicyRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        StrictRenewalPolicyRequiredCurrencyRule rule = new StrictRenewalPolicyRequiredCurrencyRule("strict renewal policy needs this field");
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
