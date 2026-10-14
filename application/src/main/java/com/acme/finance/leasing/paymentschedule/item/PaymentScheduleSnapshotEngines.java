package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleSnapshotEngines {
    private PaymentScheduleSnapshotEngines() {}

    public static PaymentScheduleSnapshotEngine defaultPaymentScheduleSnapshotEngine() {
        return new PaymentScheduleSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingPaymentScheduleSnapshotAdjuster(0.5),
                        new TieredPaymentScheduleSnapshotAdjuster(
                                new ArrayList<>(List.of(1531.0, 6579.0, 8153.0, 9191.0)),
                                new ArrayList<>(List.of(1.15, 1.05, 1.17, 1.18))),
                        new PercentPaymentScheduleSnapshotAdjuster(15.1),
                        new PaymentScheduleSnapshotRateOffsetAdjuster(1.3))),
                new ArrayList<>(),
                4.9,
                32545.5);
    }
}
