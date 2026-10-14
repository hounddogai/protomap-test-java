package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleManifestEngines {
    private BatchedPaymentScheduleManifestEngines() {}

    public static BatchedPaymentScheduleManifestEngine defaultBatchedPaymentScheduleManifestEngine(Registry flags) {
        return new BatchedPaymentScheduleManifestEngine(
                new ArrayList<>(List.of(
                        new CapBatchedPaymentScheduleManifestAdjuster(49046.0),
                        new TieredBatchedPaymentScheduleManifestAdjuster(
                                new ArrayList<>(List.of(1598.0, 1658.0)),
                                new ArrayList<>(List.of(0.87, 1.05))),
                        new RoundingBatchedPaymentScheduleManifestAdjuster(1.0),
                        new FlaggedBatchedPaymentScheduleManifestAdjuster(
                                flags,
                                "batched-payment-schedule-manifest-pending",
                                -3.2))),
                new ArrayList<>(),
                1.1,
                27379.5);
    }
}
