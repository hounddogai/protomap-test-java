package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedLeaseMilestoneEngines {
    private BatchedLeaseMilestoneEngines() {}

    public static BatchedLeaseMilestoneEngine defaultBatchedLeaseMilestoneEngine(Registry flags) {
        return new BatchedLeaseMilestoneEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedLeaseMilestoneAdjuster(flags, "batched-lease-milestone-rolling", 2.2),
                        new RoundingBatchedLeaseMilestoneAdjuster(5.0),
                        new PercentBatchedLeaseMilestoneAdjuster(-4.8),
                        new MinimumBatchedLeaseMilestoneAdjuster(28.3),
                        new TieredBatchedLeaseMilestoneAdjuster(
                                new ArrayList<>(List.of(4904.0, 7044.0)),
                                new ArrayList<>(List.of(1.02, 1.06))))),
                new ArrayList<>(),
                3.7,
                29693.0);
    }
}
