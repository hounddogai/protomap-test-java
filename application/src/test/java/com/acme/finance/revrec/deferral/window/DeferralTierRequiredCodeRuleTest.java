package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralTierRequiredCodeRule rule = new DeferralTierRequiredCodeRule("deferral tier needs this field");
        DeferralTier item = DeferralTiers.newDeferralTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
