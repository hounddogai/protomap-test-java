package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardTargetRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PurchaseCardTargetRequiredOwnerIdRule rule = new PurchaseCardTargetRequiredOwnerIdRule("purchase card target needs this field");
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
