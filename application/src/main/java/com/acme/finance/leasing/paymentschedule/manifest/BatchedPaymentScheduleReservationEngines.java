package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleReservationEngines {
    private BatchedPaymentScheduleReservationEngines() {}

    public static BatchedPaymentScheduleReservationEngine defaultBatchedPaymentScheduleReservationEngine() {
        return new BatchedPaymentScheduleReservationEngine(
                new ArrayList<>(List.of(
                        new CapBatchedPaymentScheduleReservationAdjuster(22593.0),
                        new TieredBatchedPaymentScheduleReservationAdjuster(
                                new ArrayList<>(List.of(8135.0, 8683.0)),
                                new ArrayList<>(List.of(0.83, 1.12))),
                        new MinimumBatchedPaymentScheduleReservationAdjuster(5.5))),
                new ArrayList<>(),
                2.1,
                70959.5);
    }
}
