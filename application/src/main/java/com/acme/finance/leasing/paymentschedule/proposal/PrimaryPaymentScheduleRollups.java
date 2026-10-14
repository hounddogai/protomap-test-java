package com.acme.finance.leasing.paymentschedule.proposal;

public final class PrimaryPaymentScheduleRollups {
    private PrimaryPaymentScheduleRollups() {}

    /** Starts a primary payment schedule rollup in status new. */
    public static PrimaryPaymentScheduleRollup newPrimaryPaymentScheduleRollup(String code, String name) {
        return new PrimaryPaymentScheduleRollup(
                code,
                name,
                0.0,
                "",
                0.0,
                0,
                0.0,
                "",
                PrimaryPaymentScheduleRollupStatus.NEW);
    }
}
