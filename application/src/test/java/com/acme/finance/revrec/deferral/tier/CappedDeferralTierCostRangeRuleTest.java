package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralTierCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CappedDeferralTierCostRangeRule rule = new CappedDeferralTierCostRangeRule(5.0, 4766.9);
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("x", "y");
        item.setCost(4768.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
