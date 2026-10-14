package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralTierAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DeferralTierAmountRangeRule rule = new DeferralTierAmountRangeRule(3.7, 710.8);
        DeferralTier item = DeferralTiers.newDeferralTier("x", "y");
        item.setAmount(712.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
