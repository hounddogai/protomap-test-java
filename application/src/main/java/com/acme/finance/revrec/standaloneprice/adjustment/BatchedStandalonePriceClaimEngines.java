package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedStandalonePriceClaimEngines {
    private BatchedStandalonePriceClaimEngines() {}

    public static BatchedStandalonePriceClaimEngine defaultBatchedStandalonePriceClaimEngine(Registry flags) {
        return new BatchedStandalonePriceClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedStandalonePriceClaimAdjuster(flags, "batched-standalone-price-claim-capped", 3.2),
                        new BatchedStandalonePriceClaimGraceDaysOffsetAdjuster(0.31),
                        new MinimumBatchedStandalonePriceClaimAdjuster(41.8),
                        new RoundingBatchedStandalonePriceClaimAdjuster(0.1))),
                new ArrayList<>(),
                4.3,
                98662.1);
    }
}
