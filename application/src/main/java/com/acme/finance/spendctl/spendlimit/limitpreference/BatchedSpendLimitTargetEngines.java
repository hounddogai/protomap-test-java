package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedSpendLimitTargetEngines {
    private BatchedSpendLimitTargetEngines() {}

    public static BatchedSpendLimitTargetEngine defaultBatchedSpendLimitTargetEngine(Registry flags) {
        return new BatchedSpendLimitTargetEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedSpendLimitTargetAdjuster(
                                new ArrayList<>(List.of(3125.0, 3429.0, 8097.0, 8370.0)),
                                new ArrayList<>(List.of(0.88, 1.12, 1.06, 1.08))),
                        new FlaggedBatchedSpendLimitTargetAdjuster(flags, "batched-spend-limit-target-fallback", -3.6),
                        new UnitBatchedSpendLimitTargetAdjuster(new HashMap<>(Map.of("online", 0.8, "central", 1.05))),
                        new PercentBatchedSpendLimitTargetAdjuster(13.5),
                        new CapBatchedSpendLimitTargetAdjuster(30152.0),
                        new MinimumBatchedSpendLimitTargetAdjuster(48.6))),
                new ArrayList<>(),
                3.6,
                46119.2);
    }
}
