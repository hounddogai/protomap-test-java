package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ProvisionTierTitleLengthRule rule = new ProvisionTierTitleLengthRule(86400);
        ProvisionTier item = ProvisionTiers.newProvisionTier("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
