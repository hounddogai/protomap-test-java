package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingPaymentScheduleOverrideEngines {
    private RollingPaymentScheduleOverrideEngines() {}

    public static RollingPaymentScheduleOverrideEngine defaultRollingPaymentScheduleOverrideEngine(Registry flags) {
        return new RollingPaymentScheduleOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentRollingPaymentScheduleOverrideAdjuster(7.3),
                        new MinimumRollingPaymentScheduleOverrideAdjuster(6.6),
                        new CapRollingPaymentScheduleOverrideAdjuster(10537.0),
                        new RollingPaymentScheduleOverrideCapacityOffsetAdjuster(0.18),
                        new FlaggedRollingPaymentScheduleOverrideAdjuster(
                                flags,
                                "rolling-payment-schedule-override-default",
                                -3.1),
                        new TieredRollingPaymentScheduleOverrideAdjuster(
                                new ArrayList<>(List.of(1633.0, 4678.0)),
                                new ArrayList<>(List.of(1.0, 0.85))))),
                new ArrayList<>(),
                1.3,
                45930.9);
    }
}
