package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFundPlanEngines {
    private BatchedFundPlanEngines() {}

    public static BatchedFundPlanEngine defaultBatchedFundPlanEngine(Registry flags) {
        return new BatchedFundPlanEngine(
                new ArrayList<>(List.of(
                        new LabelBatchedFundPlanAdjuster(new HashMap<>(Map.of("online", 1.29, "east", 1.21, "central", 1.11))),
                        new MinimumBatchedFundPlanAdjuster(47.7),
                        new PercentBatchedFundPlanAdjuster(24.2),
                        new FlaggedBatchedFundPlanAdjuster(flags, "batched-fund-plan-fallback", 6.5))),
                new ArrayList<>(),
                2.6,
                93754.3);
    }
}
