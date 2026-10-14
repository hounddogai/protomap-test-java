package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedDeferralTierCodeLengthRule rule = new CappedDeferralTierCodeLengthRule(120);
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
