package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTierRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RenewalTierRevisionRangeRule rule = new RenewalTierRevisionRangeRule(80, 255);
        RenewalTier item = RenewalTiers.newRenewalTier("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
