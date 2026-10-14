package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictTaxReturnPolicyRequiredTitleRule rule = new StrictTaxReturnPolicyRequiredTitleRule("strict tax return policy needs this field");
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
