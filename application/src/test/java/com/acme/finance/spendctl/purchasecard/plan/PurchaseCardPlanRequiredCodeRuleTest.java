package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PurchaseCardPlanRequiredCodeRule rule = new PurchaseCardPlanRequiredCodeRule("purchase card plan needs an entry");
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
