package com.acme.finance.leasing.paymentschedule.baseline;

public final class PrimaryPaymentScheduleItems {
    private PrimaryPaymentScheduleItems() {}

    /** Starts a primary payment schedule item in status created. */
    public static PrimaryPaymentScheduleItem newPrimaryPaymentScheduleItem(String code, String name) {
        return new PrimaryPaymentScheduleItem(
                code,
                name,
                0,
                0.0,
                "",
                "",
                false,
                0.0,
                PrimaryPaymentScheduleItemStatus.CREATED);
    }
}
