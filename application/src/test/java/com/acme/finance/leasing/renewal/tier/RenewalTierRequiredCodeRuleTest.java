package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalTierRequiredCodeRule rule = new RenewalTierRequiredCodeRule("renewal tier needs an entry");
        RenewalTier item = RenewalTiers.newRenewalTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
