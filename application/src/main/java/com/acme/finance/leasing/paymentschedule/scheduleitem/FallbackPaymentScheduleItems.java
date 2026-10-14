package com.acme.finance.leasing.paymentschedule.scheduleitem;

public final class FallbackPaymentScheduleItems {
    private FallbackPaymentScheduleItems() {}

    /** Starts a fallback payment schedule item in status requested. */
    public static FallbackPaymentScheduleItem newFallbackPaymentScheduleItem(String code, String label) {
        return new FallbackPaymentScheduleItem(
                code,
                label,
                0.0,
                "",
                "",
                "",
                "",
                0,
                FallbackPaymentScheduleItemStatus.REQUESTED);
    }
}
