package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalNavPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalNavPolicyRequiredNameRule rule = new RegionalNavPolicyRequiredNameRule("regional nav policy needs an entry");
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
