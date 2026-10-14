package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralTierCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PrimaryDeferralTierCreatedAtRangeRule rule = new PrimaryDeferralTierCreatedAtRangeRule(80, 1000);
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
