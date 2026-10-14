package com.acme.finance.leasing.paymentschedule.group;

public final class LegacyPaymentScheduleReservations {
    private LegacyPaymentScheduleReservations() {}

    /** Starts a legacy payment schedule reservation in status created. */
    public static LegacyPaymentScheduleReservation newLegacyPaymentScheduleReservation(String code, String label) {
        return new LegacyPaymentScheduleReservation(
                code,
                label,
                0,
                0,
                0.0,
                "",
                "",
                "",
                "",
                0.0,
                LegacyPaymentScheduleReservationStatus.CREATED);
    }
}
