package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardTargetCodeLengthRule rule = new PurchaseCardTargetCodeLengthRule(3600);
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
