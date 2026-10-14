package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralTierRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CappedDeferralTierRequiredExternalRefRule rule = new CappedDeferralTierRequiredExternalRefRule("capped deferral tier needs an entry");
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
