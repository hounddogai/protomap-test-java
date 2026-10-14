package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardTierRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PurchaseCardTierRequiredTitleRule rule = new PurchaseCardTierRequiredTitleRule("purchase card tier needs a value");
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
