package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedRatingBatchEngines {
    private BatchedRatingBatchEngines() {}

    public static BatchedRatingBatchEngine defaultBatchedRatingBatchEngine(Registry flags) {
        return new BatchedRatingBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedRatingBatchAdjuster(0.05),
                        new FlaggedBatchedRatingBatchAdjuster(flags, "batched-rating-batch-capped", -0.6),
                        new ChannelBatchedRatingBatchAdjuster(new HashMap<>(Map.of("west", 0.8, "online", 1.03))),
                        new TieredBatchedRatingBatchAdjuster(
                                new ArrayList<>(List.of(5723.0, 8961.0)),
                                new ArrayList<>(List.of(1.15, 1.19))),
                        new MinimumBatchedRatingBatchAdjuster(7.6))),
                new ArrayList<>(),
                4.7,
                48658.8);
    }
}
