package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedSpendLimitSlotEngines {
    private BatchedSpendLimitSlotEngines() {}

    public static BatchedSpendLimitSlotEngine defaultBatchedSpendLimitSlotEngine(Registry flags) {
        return new BatchedSpendLimitSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedSpendLimitSlotAdjuster(25.9),
                        new FlaggedBatchedSpendLimitSlotAdjuster(flags, "batched-spend-limit-slot-strict", -4.3),
                        new RoundingBatchedSpendLimitSlotAdjuster(0.25))),
                new ArrayList<>(),
                4.3,
                62485.5);
    }
}
