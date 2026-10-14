package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardGroupPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PurchaseCardGroupPhoneLengthRule rule = new PurchaseCardGroupPhoneLengthRule(1000);
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
