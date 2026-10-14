package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        StrictTaxReturnPolicyRequiredLocaleRule rule = new StrictTaxReturnPolicyRequiredLocaleRule("strict tax return policy needs a value");
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
