package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PurchaseCardRuleRequiredTitleRule rule = new PurchaseCardRuleRequiredTitleRule("purchase card rule needs this field");
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
