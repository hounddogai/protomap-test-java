package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPaymentScheduleCheckpointEngines {
    private WeightedPaymentScheduleCheckpointEngines() {}

    public static WeightedPaymentScheduleCheckpointEngine defaultWeightedPaymentScheduleCheckpointEngine() {
        return new WeightedPaymentScheduleCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentWeightedPaymentScheduleCheckpointAdjuster(5.1),
                        new MinimumWeightedPaymentScheduleCheckpointAdjuster(32.3),
                        new RoundingWeightedPaymentScheduleCheckpointAdjuster(1.0),
                        new CapWeightedPaymentScheduleCheckpointAdjuster(26089.0))),
                new ArrayList<>(),
                0.9,
                96882.5);
    }
}
