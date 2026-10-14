package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptivePurchaseCardExceptionLabelLengthRule rule = new AdaptivePurchaseCardExceptionLabelLengthRule(32);
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
