package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PurchaseCardTierTitleLengthRule rule = new PurchaseCardTierTitleLengthRule(255);
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
