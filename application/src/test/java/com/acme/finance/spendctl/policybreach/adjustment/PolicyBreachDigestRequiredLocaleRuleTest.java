package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachDigestRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        PolicyBreachDigestRequiredLocaleRule rule = new PolicyBreachDigestRequiredLocaleRule("policy breach digest needs an entry");
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
