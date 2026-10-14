package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedPaymentScheduleOverrideEngines {
    private WeightedPaymentScheduleOverrideEngines() {}

    public static WeightedPaymentScheduleOverrideEngine defaultWeightedPaymentScheduleOverrideEngine(Registry flags) {
        return new WeightedPaymentScheduleOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedPaymentScheduleOverrideAdjuster(0.05),
                        new CapWeightedPaymentScheduleOverrideAdjuster(20770.0),
                        new WeightedPaymentScheduleOverrideWindowDaysOffsetAdjuster(1.55),
                        new TieredWeightedPaymentScheduleOverrideAdjuster(
                                new ArrayList<>(List.of(4569.0, 6133.0, 8899.0, 9141.0)),
                                new ArrayList<>(List.of(1.1, 1.2, 0.82, 0.86))),
                        new FlaggedWeightedPaymentScheduleOverrideAdjuster(
                                flags,
                                "weighted-payment-schedule-override-regional",
                                -8.0),
                        new PercentWeightedPaymentScheduleOverrideAdjuster(-6.9))),
                new ArrayList<>(),
                2.1,
                99974.9);
    }
}
