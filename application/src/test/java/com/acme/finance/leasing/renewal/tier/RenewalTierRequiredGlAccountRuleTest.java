package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTierRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        RenewalTierRequiredGlAccountRule rule = new RenewalTierRequiredGlAccountRule("renewal tier needs an entry");
        RenewalTier item = RenewalTiers.newRenewalTier("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
