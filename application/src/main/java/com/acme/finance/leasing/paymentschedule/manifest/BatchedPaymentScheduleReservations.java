package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.HashMap;

public final class BatchedPaymentScheduleReservations {
    private BatchedPaymentScheduleReservations() {}

    /** Starts a batched payment schedule reservation in status new. */
    public static BatchedPaymentScheduleReservation newBatchedPaymentScheduleReservation(String code, String label) {
        return new BatchedPaymentScheduleReservation(
                code,
                label,
                0,
                0,
                "",
                new HashMap<>(),
                false,
                false,
                BatchedPaymentScheduleReservationStatus.NEW);
    }
}
