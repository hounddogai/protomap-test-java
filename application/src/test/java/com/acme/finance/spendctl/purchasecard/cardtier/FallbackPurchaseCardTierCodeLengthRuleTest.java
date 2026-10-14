package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackPurchaseCardTierCodeLengthRule rule = new FallbackPurchaseCardTierCodeLengthRule(32);
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
