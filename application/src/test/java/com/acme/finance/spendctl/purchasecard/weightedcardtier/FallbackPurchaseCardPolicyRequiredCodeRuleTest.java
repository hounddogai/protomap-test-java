package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPurchaseCardPolicyRequiredCodeRule rule = new FallbackPurchaseCardPolicyRequiredCodeRule("fallback purchase card policy needs an entry");
        FallbackPurchaseCardPolicy item = FallbackPurchaseCardPolicies.newFallbackPurchaseCardPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
