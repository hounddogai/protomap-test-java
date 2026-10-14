package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleReservationEngines {
    private PaymentScheduleReservationEngines() {}

    public static PaymentScheduleReservationEngine defaultPaymentScheduleReservationEngine() {
        return new PaymentScheduleReservationEngine(
                new ArrayList<>(List.of(
                        new TieredPaymentScheduleReservationAdjuster(
                                new ArrayList<>(List.of(2482.0, 2536.0, 7712.0, 9613.0)),
                                new ArrayList<>(List.of(1.03, 0.86, 1.17, 1.15))),
                        new MinimumPaymentScheduleReservationAdjuster(34.1),
                        new RoundingPaymentScheduleReservationAdjuster(5.0),
                        new PaymentScheduleReservationPrincipalOffsetAdjuster(1.87))),
                new ArrayList<>(),
                3.7,
                62397.3);
    }
}
