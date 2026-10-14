package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardTierApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PurchaseCardTierApprovalLimitRangeRule rule = new PurchaseCardTierApprovalLimitRangeRule(5.4, 4888.0);
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("x", "y");
        item.setApprovalLimit(4889.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
