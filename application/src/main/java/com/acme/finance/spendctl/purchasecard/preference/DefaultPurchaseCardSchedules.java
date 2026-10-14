package com.acme.finance.spendctl.purchasecard.preference;

public final class DefaultPurchaseCardSchedules {
    private DefaultPurchaseCardSchedules() {}

    /** Starts a default purchase card schedule in status new. */
    public static DefaultPurchaseCardSchedule newDefaultPurchaseCardSchedule(String code, String label) {
        return new DefaultPurchaseCardSchedule(
                code,
                label,
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                DefaultPurchaseCardScheduleStatus.NEW);
    }
}
