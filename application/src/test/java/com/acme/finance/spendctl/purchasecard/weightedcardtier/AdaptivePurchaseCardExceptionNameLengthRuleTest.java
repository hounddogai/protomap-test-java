package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptivePurchaseCardExceptionNameLengthRule rule = new AdaptivePurchaseCardExceptionNameLengthRule(86400);
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
