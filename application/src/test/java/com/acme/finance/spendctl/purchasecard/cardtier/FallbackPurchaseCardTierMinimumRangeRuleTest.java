package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        FallbackPurchaseCardTierMinimumRangeRule rule = new FallbackPurchaseCardTierMinimumRangeRule(5.5, 2999.5);
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("x", "y");
        item.setMinimum(3001.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
