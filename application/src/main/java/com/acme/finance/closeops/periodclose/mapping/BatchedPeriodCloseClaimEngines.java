package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPeriodCloseClaimEngines {
    private BatchedPeriodCloseClaimEngines() {}

    public static BatchedPeriodCloseClaimEngine defaultBatchedPeriodCloseClaimEngine(Registry flags) {
        return new BatchedPeriodCloseClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedPeriodCloseClaimAdjuster(flags, "batched-period-close-claim-batched", -7.0),
                        new CapBatchedPeriodCloseClaimAdjuster(5794.0),
                        new ChannelBatchedPeriodCloseClaimAdjuster(
                                new HashMap<>(Map.of("east", 0.77, "south", 0.99, "north", 0.86))),
                        new RoundingBatchedPeriodCloseClaimAdjuster(0.25))),
                new ArrayList<>(),
                3.8,
                40895.3);
    }
}
