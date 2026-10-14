package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingPaymentScheduleTargetEngines {
    private PendingPaymentScheduleTargetEngines() {}

    public static PendingPaymentScheduleTargetEngine defaultPendingPaymentScheduleTargetEngine(Registry flags) {
        return new PendingPaymentScheduleTargetEngine(
                new ArrayList<>(List.of(
                        new TieredPendingPaymentScheduleTargetAdjuster(
                                new ArrayList<>(List.of(3554.0, 9944.0)),
                                new ArrayList<>(List.of(0.97, 0.86))),
                        new PercentPendingPaymentScheduleTargetAdjuster(-11.0),
                        new MinimumPendingPaymentScheduleTargetAdjuster(28.0),
                        new FlaggedPendingPaymentScheduleTargetAdjuster(flags, "pending-payment-schedule-target-capped", 0.6))),
                new ArrayList<>(),
                0.6,
                60682.2);
    }
}
