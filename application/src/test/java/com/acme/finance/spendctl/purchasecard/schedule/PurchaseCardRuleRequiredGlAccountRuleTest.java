package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardRuleRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        PurchaseCardRuleRequiredGlAccountRule rule = new PurchaseCardRuleRequiredGlAccountRule("purchase card rule needs an entry");
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
