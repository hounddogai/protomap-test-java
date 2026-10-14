package com.acme.finance.leasing.paymentschedule.manifest;

public final class PendingPaymentScheduleTargets {
    private PendingPaymentScheduleTargets() {}

    /** Starts a pending payment schedule target in status planned. */
    public static PendingPaymentScheduleTarget newPendingPaymentScheduleTarget(String code, String name) {
        return new PendingPaymentScheduleTarget(
                code,
                name,
                0.0,
                "",
                "",
                0.0,
                "",
                0,
                PendingPaymentScheduleTargetStatus.PLANNED);
    }
}
