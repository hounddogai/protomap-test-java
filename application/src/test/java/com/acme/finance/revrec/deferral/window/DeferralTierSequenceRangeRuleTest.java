package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralTierSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DeferralTierSequenceRangeRule rule = new DeferralTierSequenceRangeRule(255, 86400);
        DeferralTier item = DeferralTiers.newDeferralTier("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
