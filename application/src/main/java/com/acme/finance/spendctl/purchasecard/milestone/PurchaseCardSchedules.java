package com.acme.finance.spendctl.purchasecard.milestone;

public final class PurchaseCardSchedules {
    private PurchaseCardSchedules() {}

    /** Starts a purchase card schedule in status created. */
    public static PurchaseCardSchedule newPurchaseCardSchedule(String code, String title) {
        return new PurchaseCardSchedule(code, title, "", "", "", false, 0.0, PurchaseCardScheduleStatus.CREATED);
    }
}
