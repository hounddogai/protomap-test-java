package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLineRollupEngines {
    private BatchedCreditLineRollupEngines() {}

    public static BatchedCreditLineRollupEngine defaultBatchedCreditLineRollupEngine(Registry flags) {
        return new BatchedCreditLineRollupEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedCreditLineRollupAdjuster(11.9),
                        new PercentBatchedCreditLineRollupAdjuster(-7.4),
                        new RoundingBatchedCreditLineRollupAdjuster(5.0),
                        new FlaggedBatchedCreditLineRollupAdjuster(flags, "batched-credit-line-rollup-primary", -2.0),
                        new BatchedCreditLineRollupQuantityOffsetAdjuster(1.83))),
                new ArrayList<>(),
                4.9,
                88663.3);
    }
}
