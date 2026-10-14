package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRollupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        RenewalRollupRequiredLocaleRule rule = new RenewalRollupRequiredLocaleRule("renewal rollup needs this field");
        RenewalRollup item = RenewalRollups.newRenewalRollup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
