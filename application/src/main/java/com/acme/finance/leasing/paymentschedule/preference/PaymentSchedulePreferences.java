package com.acme.finance.leasing.paymentschedule.preference;

public final class PaymentSchedulePreferences {
    private PaymentSchedulePreferences() {}

    /** Starts a payment schedule preference in status requested. */
    public static PaymentSchedulePreference newPaymentSchedulePreference(String code, String title) {
        return new PaymentSchedulePreference(
                code,
                title,
                "",
                0.0,
                "",
                "",
                0,
                0,
                PaymentSchedulePreferenceStatus.REQUESTED);
    }
}
