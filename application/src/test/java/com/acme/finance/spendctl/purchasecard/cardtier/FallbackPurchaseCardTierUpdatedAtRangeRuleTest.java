package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        FallbackPurchaseCardTierUpdatedAtRangeRule rule = new FallbackPurchaseCardTierUpdatedAtRangeRule(255, 3600);
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
