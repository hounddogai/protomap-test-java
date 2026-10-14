package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        FallbackPurchaseCardTierRequiredContactEmailRule rule = new FallbackPurchaseCardTierRequiredContactEmailRule("fallback purchase card tier needs this field");
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
