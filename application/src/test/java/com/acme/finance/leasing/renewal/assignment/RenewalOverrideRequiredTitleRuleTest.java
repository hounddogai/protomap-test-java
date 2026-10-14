package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RenewalOverrideRequiredTitleRule rule = new RenewalOverrideRequiredTitleRule("renewal override needs a value");
        RenewalOverride item = RenewalOverrides.newRenewalOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
