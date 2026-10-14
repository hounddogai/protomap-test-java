package com.acme.finance.leasing.paymentschedule.draft;

public final class RollingPaymentScheduleOverrides {
    private RollingPaymentScheduleOverrides() {}

    /** Starts a rolling payment schedule override in status draft. */
    public static RollingPaymentScheduleOverride newRollingPaymentScheduleOverride(String code, String title) {
        return new RollingPaymentScheduleOverride(
                code,
                title,
                0,
                0,
                0,
                0.0,
                0.0,
                0.0,
                "",
                "",
                RollingPaymentScheduleOverrideStatus.DRAFT);
    }
}
