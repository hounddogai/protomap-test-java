package com.acme.finance.leasing.paymentschedule.preference;

public final class ManualPaymentScheduleEntries {
    private ManualPaymentScheduleEntries() {}

    /** Starts a manual payment schedule entry in status draft. */
    public static ManualPaymentScheduleEntry newManualPaymentScheduleEntry(String code, String label) {
        return new ManualPaymentScheduleEntry(
                code,
                label,
                0,
                0,
                0.0,
                0,
                "",
                "",
                0,
                "",
                ManualPaymentScheduleEntryStatus.DRAFT);
    }
}
