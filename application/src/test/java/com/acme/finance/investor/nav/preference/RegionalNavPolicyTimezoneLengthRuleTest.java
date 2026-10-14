package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalNavPolicyTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RegionalNavPolicyTimezoneLengthRule rule = new RegionalNavPolicyTimezoneLengthRule(64);
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
