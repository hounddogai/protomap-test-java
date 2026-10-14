package com.acme.finance.spendctl.receipt.agreement;

public final class ReceiptPlans {
    private ReceiptPlans() {}

    /** Starts a receipt plan in status created. */
    public static ReceiptPlan newReceiptPlan(String code, String name) {
        return new ReceiptPlan(code, name, 0, false, 0.0, 0.0, ReceiptPlanStatus.CREATED);
    }
}
