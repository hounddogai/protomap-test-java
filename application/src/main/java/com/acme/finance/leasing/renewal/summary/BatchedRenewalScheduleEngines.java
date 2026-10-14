package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalScheduleEngines {
    private BatchedRenewalScheduleEngines() {}

    public static BatchedRenewalScheduleEngine defaultBatchedRenewalScheduleEngine(Registry flags) {
        return new BatchedRenewalScheduleEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedRenewalScheduleAdjuster(flags, "batched-renewal-schedule-lenient", -5.0),
                        new CapBatchedRenewalScheduleAdjuster(33089.0),
                        new BatchedRenewalSchedulePriorityOffsetAdjuster(0.57))),
                new ArrayList<>(),
                4.8,
                73397.2);
    }
}
