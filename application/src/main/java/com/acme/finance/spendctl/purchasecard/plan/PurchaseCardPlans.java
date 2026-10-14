package com.acme.finance.spendctl.purchasecard.plan;

public final class PurchaseCardPlans {
    private PurchaseCardPlans() {}

    /** Starts a purchase card plan in status idle. */
    public static PurchaseCardPlan newPurchaseCardPlan(String code, String title) {
        return new PurchaseCardPlan(code, title, 0.0, 0.0, 0, "", PurchaseCardPlanStatus.IDLE);
    }
}
