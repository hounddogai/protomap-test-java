package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachProfileRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PolicyBreachProfileRequiredTitleRule rule = new PolicyBreachProfileRequiredTitleRule("policy breach profile needs an entry");
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
