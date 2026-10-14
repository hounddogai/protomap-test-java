package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardPlanBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        PurchaseCardPlanBookingDateRangeRule rule = new PurchaseCardPlanBookingDateRangeRule(16, 32);
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("x", "y");
        item.setBookingDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
