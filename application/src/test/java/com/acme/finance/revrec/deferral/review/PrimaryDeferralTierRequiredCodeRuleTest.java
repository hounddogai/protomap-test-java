package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDeferralTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryDeferralTierRequiredCodeRule rule = new PrimaryDeferralTierRequiredCodeRule("primary deferral tier needs this field");
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
