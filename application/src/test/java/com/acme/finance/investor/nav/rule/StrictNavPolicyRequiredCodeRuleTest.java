package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictNavPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictNavPolicyRequiredCodeRule rule = new StrictNavPolicyRequiredCodeRule("strict nav policy needs an entry");
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
