package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackPurchaseCardTierRequiredLabelRule rule = new FallbackPurchaseCardTierRequiredLabelRule("fallback purchase card tier needs an entry");
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
