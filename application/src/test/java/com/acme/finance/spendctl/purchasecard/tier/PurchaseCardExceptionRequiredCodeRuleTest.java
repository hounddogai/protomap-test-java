package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardExceptionRequiredCodeRule rule = new PurchaseCardExceptionRequiredCodeRule("purchase card exception needs this field");
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
