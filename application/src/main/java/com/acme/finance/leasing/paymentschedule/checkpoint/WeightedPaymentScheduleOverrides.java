package com.acme.finance.leasing.paymentschedule.checkpoint;

public final class WeightedPaymentScheduleOverrides {
    private WeightedPaymentScheduleOverrides() {}

    /** Starts a weighted payment schedule override in status created. */
    public static WeightedPaymentScheduleOverride newWeightedPaymentScheduleOverride(String code, String label) {
        return new WeightedPaymentScheduleOverride(
                code,
                label,
                "",
                0.0,
                "",
                0,
                0,
                0,
                0,
                false,
                WeightedPaymentScheduleOverrideStatus.CREATED);
    }
}
