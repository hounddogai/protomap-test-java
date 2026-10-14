package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionTierRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        ProvisionTierRequiredSummaryRule rule = new ProvisionTierRequiredSummaryRule("provision tier needs this field");
        ProvisionTier item = ProvisionTiers.newProvisionTier("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
