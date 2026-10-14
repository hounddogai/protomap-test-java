package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        PurchaseCardPlanRequiredGlAccountRule rule = new PurchaseCardPlanRequiredGlAccountRule("purchase card plan needs a value");
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
