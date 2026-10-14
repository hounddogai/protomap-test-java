package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PurchaseCardPlanInterestRateRangeRule rule = new PurchaseCardPlanInterestRateRangeRule(0.0, 1621.3);
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("x", "y");
        item.setInterestRate(1622.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
