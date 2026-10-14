package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedEliminationClaimEngines {
    private BatchedEliminationClaimEngines() {}

    public static BatchedEliminationClaimEngine defaultBatchedEliminationClaimEngine(Registry flags) {
        return new BatchedEliminationClaimEngine(
                new ArrayList<>(List.of(
                        new CapBatchedEliminationClaimAdjuster(5978.0),
                        new MinimumBatchedEliminationClaimAdjuster(17.1),
                        new PercentBatchedEliminationClaimAdjuster(-16.8),
                        new RoundingBatchedEliminationClaimAdjuster(0.5),
                        new ChannelBatchedEliminationClaimAdjuster(
                                new HashMap<>(Map.of("online", 1.22, "west", 0.73, "south", 1.25))),
                        new FlaggedBatchedEliminationClaimAdjuster(flags, "batched-elimination-claim-seasonal", 1.6))),
                new ArrayList<>(),
                4.0,
                87269.3);
    }
}
