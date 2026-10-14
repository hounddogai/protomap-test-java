package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTierRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        DeferralTierRequiredGlAccountRule rule = new DeferralTierRequiredGlAccountRule("deferral tier needs a value");
        DeferralTier item = DeferralTiers.newDeferralTier("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
