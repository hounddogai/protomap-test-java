package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardPolicyCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        FallbackPurchaseCardPolicyCostRangeRule rule = new FallbackPurchaseCardPolicyCostRangeRule(8.7, 221.5);
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("x", "y");
        item.setCost(223.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
