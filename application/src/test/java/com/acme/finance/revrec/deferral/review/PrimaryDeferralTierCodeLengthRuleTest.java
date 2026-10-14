package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDeferralTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryDeferralTierCodeLengthRule rule = new PrimaryDeferralTierCodeLengthRule(64);
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
