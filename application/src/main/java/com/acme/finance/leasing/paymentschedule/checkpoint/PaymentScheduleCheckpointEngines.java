package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleCheckpointEngines {
    private PaymentScheduleCheckpointEngines() {}

    public static PaymentScheduleCheckpointEngine defaultPaymentScheduleCheckpointEngine() {
        return new PaymentScheduleCheckpointEngine(
                new ArrayList<>(List.of(
                        new CategoryPaymentScheduleCheckpointAdjuster(new HashMap<>(Map.of("east", 1.06, "central", 1.16))),
                        new PaymentScheduleCheckpointBatchSizeOffsetAdjuster(1.62),
                        new TieredPaymentScheduleCheckpointAdjuster(
                                new ArrayList<>(List.of(899.0, 6515.0)),
                                new ArrayList<>(List.of(0.89, 1.15))),
                        new MinimumPaymentScheduleCheckpointAdjuster(14.7),
                        new CapPaymentScheduleCheckpointAdjuster(30223.0),
                        new RoundingPaymentScheduleCheckpointAdjuster(1.0))),
                new ArrayList<>(),
                2.5,
                26112.5);
    }
}
