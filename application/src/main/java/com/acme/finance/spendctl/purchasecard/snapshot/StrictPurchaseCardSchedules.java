package com.acme.finance.spendctl.purchasecard.snapshot;

public final class StrictPurchaseCardSchedules {
    private StrictPurchaseCardSchedules() {}

    /** Starts a strict purchase card schedule in status new. */
    public static StrictPurchaseCardSchedule newStrictPurchaseCardSchedule(String code, String title) {
        return new StrictPurchaseCardSchedule(
                code,
                title,
                false,
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                StrictPurchaseCardScheduleStatus.NEW);
    }
}
