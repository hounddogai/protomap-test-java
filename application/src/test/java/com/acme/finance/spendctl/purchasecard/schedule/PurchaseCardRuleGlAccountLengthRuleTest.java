package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardRuleGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        PurchaseCardRuleGlAccountLengthRule rule = new PurchaseCardRuleGlAccountLengthRule(32);
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("x", "y");
        item.setGlAccount("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
