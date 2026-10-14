package com.acme.finance.leasing.paymentschedule.baseline;

public final class WeightedPaymentScheduleCheckpoints {
    private WeightedPaymentScheduleCheckpoints() {}

    /** Starts a weighted payment schedule checkpoint in status new. */
    public static WeightedPaymentScheduleCheckpoint newWeightedPaymentScheduleCheckpoint(String code, String label) {
        return new WeightedPaymentScheduleCheckpoint(
                code,
                label,
                0,
                "",
                0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                WeightedPaymentScheduleCheckpointStatus.NEW);
    }
}
