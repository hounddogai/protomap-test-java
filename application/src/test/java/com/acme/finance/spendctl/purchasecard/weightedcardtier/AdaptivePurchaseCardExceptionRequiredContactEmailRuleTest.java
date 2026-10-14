package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        AdaptivePurchaseCardExceptionRequiredContactEmailRule rule = new AdaptivePurchaseCardExceptionRequiredContactEmailRule(
                "adaptive purchase card exception needs an entry");
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
