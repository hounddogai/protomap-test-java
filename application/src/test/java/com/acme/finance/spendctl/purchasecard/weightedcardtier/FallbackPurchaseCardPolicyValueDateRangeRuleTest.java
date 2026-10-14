package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardPolicyValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        FallbackPurchaseCardPolicyValueDateRangeRule rule = new FallbackPurchaseCardPolicyValueDateRangeRule(32, 80);
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
