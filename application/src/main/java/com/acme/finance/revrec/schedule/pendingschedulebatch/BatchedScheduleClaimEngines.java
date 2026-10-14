package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedScheduleClaimEngines {
    private BatchedScheduleClaimEngines() {}

    public static BatchedScheduleClaimEngine defaultBatchedScheduleClaimEngine(Registry flags) {
        return new BatchedScheduleClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedScheduleClaimAdjuster(1.0),
                        new FlaggedBatchedScheduleClaimAdjuster(flags, "batched-schedule-claim-tiered", -6.0),
                        new CapBatchedScheduleClaimAdjuster(49634.0),
                        new MinimumBatchedScheduleClaimAdjuster(45.8),
                        new BatchedScheduleClaimScoreOffsetAdjuster(1.59),
                        new PercentBatchedScheduleClaimAdjuster(14.0))),
                new ArrayList<>(),
                0.6,
                55768.3);
    }
}
