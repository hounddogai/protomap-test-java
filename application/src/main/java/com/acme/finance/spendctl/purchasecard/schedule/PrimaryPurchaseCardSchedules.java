package com.acme.finance.spendctl.purchasecard.schedule;

public final class PrimaryPurchaseCardSchedules {
    private PrimaryPurchaseCardSchedules() {}

    /** Starts a primary purchase card schedule in status open. */
    public static PrimaryPurchaseCardSchedule newPrimaryPurchaseCardSchedule(String code, String name) {
        return new PrimaryPurchaseCardSchedule(code, name, 0, 0, "", PrimaryPurchaseCardScheduleStatus.OPEN);
    }
}
