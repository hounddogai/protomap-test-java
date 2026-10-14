package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalNavPolicyContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        RegionalNavPolicyContactEmailLengthRule rule = new RegionalNavPolicyContactEmailLengthRule(86400);
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
