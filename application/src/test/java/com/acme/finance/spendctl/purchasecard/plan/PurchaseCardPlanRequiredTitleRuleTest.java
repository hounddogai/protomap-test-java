package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PurchaseCardPlanRequiredTitleRule rule = new PurchaseCardPlanRequiredTitleRule("purchase card plan needs an entry");
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
